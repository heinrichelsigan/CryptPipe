using EU.CqrXs.Crypt.Cipher;
using EU.CqrXs.Crypt.EnDeCoding;
using EU.CqrXs.Crypt.Hash;
using EU.CqrXs.Gui.Controls;
using EU.CqrXs.Gui.Helper;
using EU.CqrXs.Gui.Properties;
using EU.CqrXs.Gui.Sound;
using EU.CqrXs.Util;
using EU.CqrXs.Zip;
using System.Diagnostics;
using System.Net;
using System.Text;

namespace EU.CqrXs.Gui.Forms
{
    public class EncryptFormBase : System.Windows.Forms.Form, IPlayable
    {
        protected internal static bool isClosing = false;
        protected internal static byte fortuneByte = 0x0;
        internal static readonly Lock _Lock = new();
        protected internal static HashSet<string> HashFiles = new HashSet<string>();
        protected internal Cursor NormalCursor, NoDropCursor;
        protected internal bool isDragMode = false;
        protected internal System.Windows.Forms.DragDropEffects _dragDropEffect = System.Windows.Forms.DragDropEffects.None;
        protected internal CipherPipe? CPipe;
        protected internal SecureCipherPipe? SPipe;
        
        protected internal delegate void SetLabelTextVisibleCallback(System.Windows.Forms.Label label, string text, bool visible = true);
        protected internal delegate void SetLabelBackColorCallback(System.Windows.Forms.Label label, Color backColor);
        protected internal delegate void SetGroupBoxTextCallback(System.Windows.Forms.GroupBox groupBox, string headerText);
        protected internal delegate void SetPictureBoxCallback(System.Windows.Forms.PictureBox pictBox, Image image, string tagTxt, bool show);
        protected internal delegate void SetStatusLabelTextCallback(System.Windows.Forms.ToolStripStatusLabel tsLabel, string text);
        protected internal delegate void SetProgressBarValueCallback(System.Windows.Forms.ProgressBar pBar, int pVal);

        protected override void OnLoad(EventArgs e)
        {
            base.OnLoad(e);
        }

        #region delegates and async delegates to set GUI controls from any thread not only GUI thread


        /// <summary>
        /// SetLabelText delegate to set a text to <see cref="Label"/> across threads
        /// </summary>
        /// <param name="label">the label</param>
        /// <param name="text"><see cref="string">text</see>/param>
        protected internal virtual void SetLabelTextVisible(Label label, string text, bool visible = true)
        {
            if (label != null)
            {
                if (label.InvokeRequired)
                {
                    SetLabelTextVisibleCallback setLabelVisibleText = delegate (Label lbl, string labelText, bool labelVisible)
                    {
                        if (lbl != null)
                        {
                            lbl.Text = labelText ?? "";
                            lbl.Visible = labelVisible;
                        }
                    };
                    try
                    {
                        Invoke(setLabelVisibleText, new object[] { label, text, visible });
                    }
                    catch (System.Exception exDelegate)
                    {
                        Area23Log.LogOriginMsgEx(this.Name, $"Exception in delegate SetLabelText Text: \"{text}\".\n", exDelegate);
                    }
                }
                else
                {
                    if (label != null)
                    {
                        label.Text = text ?? "";
                        label.Visible = visible;
                    }
                }
            }
        }

        /// <summary>
        /// SetLabelBackColor delegate to set <see cref="Color">Backcolor</see> for <see cref="Label"/> across threads
        /// </summary>
        /// <param name="label">the label</param>
        /// <param name="backColor"><see cref="Color">backColor</see>/param>
        protected internal virtual void SetLabelBackColor(Label label, Color backColor)
        {
            if (label != null)
            {
                if (label.InvokeRequired)
                {
                    SetLabelBackColorCallback setLabelBackColor = delegate (Label lbl, Color bgColor)
                    {
                        if (lbl != null)
                            lbl.BackColor = bgColor;
                    };
                    try
                    {
                        Invoke(setLabelBackColor, new object[] { label, backColor });
                    }
                    catch (System.Exception exDelegate)
                    {
                        Area23Log.LogOriginMsgEx(this.Name, $"Exception in delegate SetLabelBackColor Color: \"{backColor.ToString()}\".\n", exDelegate);
                    }
                }
                else
                {
                    if (label != null)
                        label.BackColor = backColor;
                }
            }
        }
        
        protected internal virtual void SetProgressBarValue(ProgressBar pBar, int pVal)
        {
            
            if (pBar != null)
            {
                if (pBar.InvokeRequired)
                {
                    SetProgressBarValueCallback pbarCall = delegate (ProgressBar prBar, int prVal)
                    {
                        if (prBar != null)
                            prBar.Value = prVal;
                    };
                    try
                    {
                        Invoke(pbarCall, new object[] { pBar, pVal });
                    }
                    catch (System.Exception exDelegate)
                    {
                        Area23Log.LogOriginMsgEx(this.Name, $"Exception in delegate SetProgressBarValue value: \"{pVal}\".\n", exDelegate);
                    }
                }
                else
                {
                    if (pBar != null)
                        pBar.Value = pVal;
                }
            }
        }

        /// <summary>
        /// SetGBoxText delegate to set a text to <see cref="GroupBox"/> across threads
        /// </summary>
        /// <param name="text">text header for GroupBox</param>
        protected internal virtual void SetGBoxText(GroupBox groupBox, string text)
        {
            string textToSet = (!string.IsNullOrEmpty(text)) ? text : string.Empty;
            if (groupBox != null)
            {
                if (groupBox.InvokeRequired)
                {
                    SetGroupBoxTextCallback setGroupBoxText = delegate (GroupBox gBox, string hText)
                    {
                        if (gBox != null && hText != null)
                            gBox.Text = hText;
                    };
                    try
                    {
                        Invoke(setGroupBoxText, new object[] { groupBox, textToSet });
                    }
                    catch (System.Exception exDelegate)
                    {
                        Area23Log.LogOriginMsgEx(this.Name, $"Exception in delegate SetGBoxText text: \"{textToSet}\".\n", exDelegate);
                    }
                }
                else
                {
                    if (groupBox != null && textToSet != null)
                        groupBox.Text = textToSet;
                }
            }
        }


        /// <summary>
        /// SwitchAddAlgo
        /// </summary>
        /// <param name="cipherEnum"></param>
        /// <param name="groupBoxFiles"></param>
        protected internal virtual void SwitchAddAlgo(CipherEnum cipherEnum, GroupBoxFiles groupBoxFiles)
        {
            switch (cipherEnum)
            {
                case CipherEnum.BlowFish:
                    SetPictureBoxImage(groupBoxFiles.pictureBoxFileIn, Properties.Resources.blowfish, "", true);
                    break;
                case CipherEnum.Fish2:
                    SetPictureBoxImage(groupBoxFiles.pictureBoxFileIn, Properties.Resources.TwoFish, "", true);
                    break;
                case CipherEnum.Fish3:
                    //case CipherEnum.ThreeFish256:
                    SetPictureBoxImage(groupBoxFiles.pictureBoxFileIn, Properties.Resources.ThreeFish, "", true);
                    break;
                case CipherEnum.Serpent:
                    SetPictureBoxImage(groupBoxFiles.pictureBoxFileIn, Properties.Resources.Serpent, "", true);
                    break;
                case CipherEnum.SkipJack:
                    SetPictureBoxImage(groupBoxFiles.pictureBoxFileIn, Properties.Resources.SkipJack, "", true);
                    break;
                case CipherEnum.XTea:
                    SetPictureBoxImage(groupBoxFiles.pictureBoxFileIn, Properties.Resources.XTea, "", true);
                    break;
                case CipherEnum.Tea:
                    SetPictureBoxImage(groupBoxFiles.pictureBoxFileIn, Properties.Resources.Tea, "", true);
                    break;
                case CipherEnum.Des:
                    SetPictureBoxImage(groupBoxFiles.pictureBoxFileIn, Properties.Resources.Des, "", true);
                    break;
                case CipherEnum.Des3:
                case CipherEnum.Des3Net:
                    SetPictureBoxImage(groupBoxFiles.pictureBoxFileIn, Properties.Resources.TripleDes, "", true);
                    break;
                case CipherEnum.RC2:
                case CipherEnum.RC4:
                case CipherEnum.RC532:
                case CipherEnum.RC564:
                case CipherEnum.RC6:
                    SetPictureBoxImage(groupBoxFiles.pictureBoxFileIn, Properties.Resources.RC, "", true);
                    break;
                case CipherEnum.Camellia:
                case CipherEnum.CamelliaLight:
                    SetPictureBoxImage(groupBoxFiles.pictureBoxFileIn, Properties.Resources.Camellia, "", true);
                    break;
                case CipherEnum.ChaCha:
                case CipherEnum.ChaCha7539:
                case CipherEnum.HC128:
                case CipherEnum.HC256:
                case CipherEnum.Isaac:
                case CipherEnum.Salsa20:
                case CipherEnum.Vmpc:
                case CipherEnum.VmpcKsa3:
                case CipherEnum.XChaCha20:
                case CipherEnum.XSalsa20:
                    SetPictureBoxImage(groupBoxFiles.pictureBoxFileIn, Properties.Resources.StreamCipher, "", true);
                    break;
                //case CipherEnum.AesCcm:
                //case CipherEnum.AesGcm:
                //case CipherEnum.Ascon:
                //case CipherEnum.ChachaPoly:
                //    SetPictureBoxImage(groupBoxFiles.pictureBoxFileIn, Properties.Resources.AEADCipher, "", true);
                //    break;
                //case CipherEnum.AesWrapPad:
                //case CipherEnum.Des3Wrap:
                //// case CipherEnum.SeedWrap:
                //case CipherEnum.Rfc3394Wrap:
                //case CipherEnum.Rfc3211Wrap:
                //case CipherEnum.Rfc5649Wrap:
                //case CipherEnum.RC2Wrap:
                //    SetPictureBoxImage(groupBoxFiles.pictureBoxFileIn, Properties.Resources.WrapCipher, "", true);
                //    break;
                case CipherEnum.ZenMatrix:
                case CipherEnum.ZenMatrix2:
                    SetPictureBoxImage(groupBoxFiles.pictureBoxFileIn, Properties.Resources.ZenMatrix, "", true);
                    break;
                default:
                    SetPictureBoxImage(groupBoxFiles.pictureBoxFileIn, Properties.Resources.Algo, "", true);
                    break;
            }
        }


        /// <summary>
        /// SetPictureBoxImage delegate to set an <see cref="Image"/> in <see cref="PictureBox"/> across threads
        /// </summary>
        /// <param name="pictBox">the PictureBox</param>
        /// <param name="image">the Image</param>
        /// <param name="visible">true, if visible, false if invisible</param>
        protected internal virtual void SetPictureBoxImage(PictureBox pictBox, Image image, string tagText = "", bool visible = true)
        {
            if (pictBox != null && image != null)
            {
                if (pictBox.InvokeRequired)
                {
                    SetPictureBoxCallback setPictureBoxDelegate = delegate (PictureBox pBox, Image img, string tagTxt, bool showing)
                    {
                        if (pBox != null && img != null && tagTxt != null)
                        {
                            pBox.Image = img;
                            pBox.Tag = tagTxt;
                            pBox.Visible = showing;
                        }
                    };
                    try
                    {
                        Invoke(setPictureBoxDelegate, new object[] { pictBox, image, tagText, visible });
                    }
                    catch (System.Exception exDelegate)
                    {
                        Area23Log.LogOriginMsgEx(this.Name, $"Exception in delegate SetPictureBoxImage image: \"{image}\", tag: \"{tagText}\".\n", exDelegate);
                    }
                }
                else
                {
                    if (pictBox != null && tagText != null && image != null)
                    {
                        pictBox.Image = image;
                        pictBox.Tag = tagText;
                        pictBox.Visible = visible;
                    }
                }
            }
        }

        protected internal virtual void SetPictureBox(PictureBox pictBox, Bitmap bmp, string tagText, bool visible = true) => SetPictureBoxImage(pictBox, (Image)bmp, tagText, visible);

        protected internal virtual void SetStatusLabelText(System.Windows.Forms.ToolStripStatusLabel tsLabel, string text)
        {            
            if (tsLabel != null)
            {
                ToolStrip? tsParent = tsLabel.GetCurrentParent();
                if (tsParent != null && tsParent.InvokeRequired)
                {
                    SetStatusLabelTextCallback setStatusLabelTextCallback = delegate (ToolStripStatusLabel tlbl, string msg)
                    {
                        if (tlbl != null)
                            tlbl.Text = msg ?? "";
                    };
                    try
                    {
                        Invoke(setStatusLabelTextCallback, new object[] { tsLabel, text });
                    }
                    catch (System.Exception exDelegate)
                    {
                        Area23Log.LogOriginMsgEx(this.Name, $"Exception in delegate SetStatusLabelTextCallback Text: \"{text}\".\n", exDelegate);
                    }
                }
                else
                {
                    if (this != null && tsLabel != null)
                        tsLabel.Text = text ?? "";
                }
            }
        }

        #endregion delegates and async delegates to set GUI controls from any thread not only GUI thread


        #region getter methods


        /// <summary>
        /// GetCipherEnums gets all cipher algos for the cipher pipeline
        /// </summary>
        /// <param name="sorted">sort list with all cipher algos, default true</param>
        /// <returns><see cref="T:string[]"/></returns>
        protected internal virtual string[] GetCipherEnums(bool sorted = true)
        {
            List<string> cipherEnums = new List<string>();
            foreach (object item in Enum.GetValues(typeof(EU.CqrXs.Crypt.Cipher.CipherEnum)))
                cipherEnums.Add(item.ToString());
            if (sorted)
                cipherEnums.Sort();
            return cipherEnums.ToArray();
        }

        /// <summary>
        /// GetEmailFromRegistry reads user email address from registry database
        /// </summary>
        /// <returns>user email adddress or anonymous ftp.cdrom.com</returns>
        public string GetEmailFromRegistry()
        {
            Task<string> task = Task<string>.Run<string>(async () => await GetEmailOrIpAsync());
            return task.Result;
        }

        public async Task<string> GetEmailOrIpAsync()
        {
            string keyFromSession = (string)AppDomain.CurrentDomain.GetData(Constants.PIPE_KEY_ID);
            if (!string.IsNullOrEmpty(keyFromSession))
                return keyFromSession;

            string email = RegistryAccessor.GetEmailFromRegistry();
            // string clientName = await EU.CqrXs.Net.Address.GetConnectedIpAddressHostNameAsync();
            // if (!string.IsNullOrEmpty(clientName.ToString()))
            // {
            // email = clientName;
            // }
            AppDomain.CurrentDomain.SetData(Constants.PIPE_KEY_ID, email);
            return email;
        }

        #endregion getter methods

        #region DragNDrop

        internal virtual void Drag_Over(object sender, System.Windows.Forms.DragEventArgs e)
        {
            string[] files = new string[1];

            if (e != null && e.Data != null && (e.Data.GetDataPresent(System.Windows.Forms.DataFormats.FileDrop) || e.Data.GetDataPresent(typeof(string[]))))
            {
                if (((files = (string[])e.Data.GetData(System.Windows.Forms.DataFormats.FileDrop)) != null) && files.Length > 0)
                {
                    DragEnterOver(files, DragNDropState.DragOver, e);
                }
            }
        }

        internal virtual void Give_FeedBack(object sender, System.Windows.Forms.GiveFeedbackEventArgs e)
        {
            if (e != null)
            {
                // Sets the custom cursor based upon the effect.
                e.UseDefaultCursors = false;
                _dragDropEffect = e.Effect;
                NormalCursor = new Cursor(Properties.Resources.icon_file_warning.Handle);
                NoDropCursor = new Cursor(Properties.Resources.icon_file_working.Handle);
                Cursor.Current = (isDragMode) ? NormalCursor : NoDropCursor;
                // HOTFIX: no drop cursor
                // Cursor.Current = (!firstLeavedDropTarget) ? MyNormalCursor : MyNoDropCursor;
            }
        }

        public virtual void DragEnterOver(string[] files, DragNDropState dragNDropState, System.Windows.Forms.DragEventArgs e)
        {
        }

        #endregion DragNDrop


        #region AboutHelpExitClose

        protected internal virtual void menuVisualMode_Change(object sender, EventArgs e)
        {
            string args = string.Empty;

            if (sender != null && sender is ToolStripMenuItem tsmi)
            {
                if (tsmi.Checked == false)
                {                    
                    if (tsmi.Name.Contains("menuVisualModes"))
                    {                        
                        tsmi.Checked = true;
                        
                        Program.mainFormName = this.Name;
                        args += this.Name;
                        HideAllOtherForms(Program.mainFormName, true);

                        if (tsmi.Name == "menuVisualModesItemClassic")
                        {
                            args += " classic";
                            Application.SetColorMode(SystemColorMode.Classic);
                        }
                        else if (tsmi.Name == "menuVisualModesItemDark")
                        {
                            args += " dark";
                            Application.SetColorMode(SystemColorMode.Dark);
                        }
                        else if (tsmi.Name == "menuVisualModesItemSystem")
                        {
                            args += " system";
                            Application.SetColorMode(SystemColorMode.System);
                        }

                        this.Hide();

                        try
                        {
                            Program.ReleaseCloseDisposeMutex();
                        }
                        catch { }
                        try
                        {
                            this.RemoveOwnedForm(this.Owner);
                        }
                        catch { }
                        
                        // Task.Run(() => 
                        Process.Start(new ProcessStartInfo
                        {
                            UseShellExecute = true,
                            WorkingDirectory = Environment.CurrentDirectory,
                            FileName = Path.Combine(Program.ProgDirPazh, Program.ProgName), // "EU.CqrXs.Gui.Restart.bat"
                            Arguments = args + " restart"
                        });
                        // );

                        Application.ExitThread();
                        this.Dispose(true);
                        try
                        {
                            System.Windows.Forms.Application.Exit();
                        }
                        catch { }
                        finally
                        {
                            Environment.Exit(0);
                        }
                        
                        return;                                               
                    }
                }
            }
        }

        protected internal virtual async Task menuAbout_Click(object sender, EventArgs e)
        {
            AboutDialog aboutDialog = new AboutDialog();
            await aboutDialog.ShowDialogAsync();  
        }


        protected internal virtual async Task menuHelp_Click(object sender, EventArgs e)
        {
            // System.Windows.Forms.Help.ShowHelp(this, Resources.HelpUrl);
            System.Windows.Forms.Help.ShowHelp(this, Resources.HelpUrl, HelpNavigator.TableOfContents, "cqrxs.eu");
        }



        /// <summary>
        /// Switches to complex WinForm <see cref="EncryptFormMultiControls"/>
        /// </summary>
        /// <param name="sender"></param>
        /// <param name="e"></param>
        /// <returns><see cref="Task"/></returns>
        protected internal virtual void menuMainComplex_Click(object sender, EventArgs e)
        {
            if (Program.formComplex == null || Program.formComplex.Disposing)
            {
                Program.formComplex = new EncryptFormMultiControls();
            }
            try
            {
                Program.formComplex.Show();
            }
            catch (Exception exShow)
            {
                Area23Log.LogOriginEx("menuMainComplex_Click", exShow, 1);
                Program.formComplex = new EncryptFormMultiControls();
                Program.formComplex.Show();
            }
            try
            {
                HideAllOtherForms("EncryptFormMultiControls");
            }
            catch (Exception exHide)
            {
                Area23Log.LogOriginEx("menuMainComplex_Click", exHide, 1);
            }

            this.Hide();
            Program.formComplex.Focus();
        }


        internal void menuMainFormSimple_Click(object sender, EventArgs e)
        {
            if (Program.formSimple == null || Program.formSimple.Disposing)
            {
                Program.formSimple = new EncryptFormSimple();
            }
            try
            {
                Program.formSimple.Show();
            }
            catch (Exception exShow)
            {
                Area23Log.LogOriginEx("menuMainFormSimple_Click", exShow, 1);
                Program.formSimple = new EncryptFormSimple();
                Program.formSimple.Show();
            }
            try
            {
                HideAllOtherForms("EncryptFormSimple");
            }
            catch (Exception exHide)
            {
                Area23Log.LogOriginEx("menuMainFormSimple_Click", exHide, 1);
            }
            this.Hide();

            Program.formSimple.Focus();
        }

        protected internal void menuMainFormAeadCipher_Click(object sender, EventArgs e)
        {
            if (Program.formAead == null || Program.formAead.Disposing)
            {
                Program.formAead = new EncryptFormAeadCipher();
            }
            try
            {
                Program.formAead.Show();
            }
            catch (Exception exShow)
            {
                Area23Log.LogOriginEx("menuMainFormAeadCipher_Click", exShow, 1);
                Program.formAead = new EncryptFormAeadCipher();
                Program.formAead.Show();
            }
            try
            {
                HideAllOtherForms("EncryptFormAeadCipher");
            }
            catch (Exception exHide)
            {
                Area23Log.LogOriginEx("menuMainFormAeadCipher_Click", exHide, 1);
            }
            this.Hide();

            Program.formAead.Focus();
        }


        /// <summary>
        /// Shows OneTwoThreeFish Demo form 
        /// </summary>
        /// <param name="sender"></param>
        /// <param name="e"></param>
        /// <returns><see cref="T:Task"</returns>
        protected internal virtual void menuMainFormOneTwoThreeFish_Click(object sender, EventArgs e)
        {
            if (Program.form123Fish == null || Program.form123Fish.Disposing)
            {
                Program.form123Fish = new OneTwoThreeFish();
            }
            try
            {
                Program.form123Fish.Show();
            }
            catch (Exception exShow)
            {
                Area23Log.LogOriginEx("menuMainFormOneTwoThreeFish_Click", exShow, 1);
                Program.form123Fish = new OneTwoThreeFish();
                Program.form123Fish.Show();
            }
            try
            {
                HideAllOtherForms("OneTwoThreeFish");
            }
            catch (Exception exHide)
            {
                Area23Log.LogOriginEx("menuMainItemOneTwoThreeFish_Click", exHide, 1);
            }
            this.Hide();

            Program.form123Fish.Focus();
        }


        internal void menuOptionsModeZenMatrix_Click(object sender, EventArgs e)
        {
            if (Program.formZenMatrix == null || Program.formZenMatrix.Disposing)
            {
                Program.formZenMatrix = new ZenMatrixForm();
            }
            try
            {
                Program.formZenMatrix.Show();
            }
            catch (Exception exShow)
            {
                Area23Log.LogOriginEx("menuMainItemZenMatrixTest_Click", exShow, 1);
                Program.formZenMatrix = new ZenMatrixForm();
                Program.formZenMatrix.Show();
            }
            try
            {
                HideAllOtherForms("ZenMatrixForm");
            }
            catch (Exception exHide)
            {
                Area23Log.LogOriginEx("menuMainItemZenMatrixTest_Click", exHide, 1);
            }
            this.Hide();

            Program.formZenMatrix.Focus();
        }


        protected internal virtual void HideAllOtherForms(string formToKeepVisibleName, bool closeInsteadHide = false)
        {
            if (Program.formZenMatrix != null && !Program.formZenMatrix.Disposing && Program.formZenMatrix.Name != formToKeepVisibleName)
            {
                Program.formZenMatrix.Hide();
                if (closeInsteadHide && Program.formZenMatrix != null && !Program.formZenMatrix.Disposing)
                    Program.formZenMatrix.Close();
            }
            if (Program.form123Fish != null && !Program.form123Fish.Disposing && Program.form123Fish.Name != formToKeepVisibleName)
            {
                Program.form123Fish.Hide();
                if (closeInsteadHide && Program.form123Fish != null && !Program.form123Fish.Disposing)
                    Program.form123Fish.Close();
            }
            if (Program.formSimple != null && !Program.formSimple.Disposing && Program.formSimple.Name != formToKeepVisibleName)
            {
                Program.formSimple.Hide();
                // if (closeInsteadHide && Program.formSimple != null && !Program.formSimple.Disposing)
                // Program.formSimple.Close();
            }
            if (Program.formComplex != null && !Program.formComplex.Disposing && Program.formComplex.Name != formToKeepVisibleName)
            {
                Program.formComplex.Hide();
                // if (closeInsteadHide && Program.formComplex != null && !Program.formComplex.Disposing)
                //     Program.formComplex.Close();
            }
        }


        protected internal virtual void menuFileExit_Click(object sender, EventArgs e)
        {
            menuFileExit_Close(sender, new FormClosedEventArgs(CloseReason.UserClosing));
        }

        protected internal virtual void menuFileExit_Close(object sender, FormClosedEventArgs e)
        {            
            lock (EncryptFormBase._Lock)
            {
                if (isClosing == true)
                    return;
                
                isClosing = true;
            }

            try
            {
                Program.ReleaseCloseDisposeMutex();
            }
            catch (Exception ex)
            {
                Area23Log.LogOriginMsgEx("BaseChatForm", "menuFileExit_Click", ex);
            }

            try
            {
                if (Program.form123Fish != null && this.Name != Program.form123Fish.Name && !Program.form123Fish.Disposing)
                {
                    Program.form123Fish.Dispose();
                }
                if (Program.formSimple != null && this.Name != Program.formSimple.Name && !Program.formSimple.Disposing)
                {
                    Program.formSimple.Dispose();
                }
                if (Program.formComplex != null && this.Name != Program.formComplex.Name && !Program.formComplex.Disposing)
                {
                    Program.formComplex.Dispose();
                }
                if (Program.formAead != null && this.Name != Program.formAead.Name && !Program.formAead.Disposing)
                {
                    Program.formAead.Dispose();
                }
                if (Program.formZenMatrix != null && this.Name != Program.formZenMatrix.Name && !Program.formZenMatrix.Disposing)
                {
                    Program.formZenMatrix.Dispose();
                }
            }
            catch (Exception ex)
            {
                Area23Log.LogOriginMsgEx("BaseChatForm", "program forms disposing", ex);
            }

            Application.ExitThread();
            Dispose();
            Application.Exit();
            Environment.Exit(0);
        }

        #endregion AboutHelpExitClose


        #region verify output file

        public SecureCipherPipe? GetSPipeFromFileName(string fileName)
        {
            if (string.IsNullOrEmpty(fileName))
                throw new ArgumentNullException(nameof(fileName));

            string origName = fileName.StripSecureCipherPipeFromFileName(out SecureCipherPipe? fPipe);
            if (fPipe != null && 
                (!string.IsNullOrEmpty(fPipe.PipeString) || fPipe.ZType != ZipType.None || fPipe.EncodeType != EncodingType.None || fPipe.KHash != KeyHash.Hex))
            {
                SPipe = new SecureCipherPipe(fPipe);
                return SPipe;
            }

            return null;
        }

        public CipherPipe? GetCPipeFromFileName(string fileName)
        {
            if (string.IsNullOrEmpty(fileName))
                throw new ArgumentNullException(nameof(fileName));

            string origName = fileName.StripCipherPipeFromFileName(out CipherPipe? fPipe);
            if (fPipe != null &&
                (!string.IsNullOrEmpty(fPipe.PipeString) || fPipe.ZType != ZipType.None || fPipe.EncodeType != EncodingType.None || fPipe.KHash != KeyHash.Hex))
            {
                CPipe = fPipe;
                return CPipe;
            }

            return null;
        }

        public async Task<bool> VerifyEncryptedFileBytesAsync(string inFilePath, string outFilePath, string key, string hash, CipherPipe cPipe)
        {
            byte[] fileBytes = await System.IO.File.ReadAllBytesAsync(outFilePath);
            // string encodingOutFile = await System.IO.File.ReadAllTextAsync(outFilePath);
            byte[] outBytes = cPipe.DecodeDecrpytBytes(fileBytes, key, hash, cPipe.EncodeType, cPipe.ZType, cPipe.KHash, cPipe.CMode2);
            // string outFileDecrypt = Path.GetFileName(outFilePath).Replace(cPipe.ZType.GetZipTypeExtension(), "").Replace("." + cPipe.PipeString, "").Replace(cPipe.EncodeType.GetEnCodingExtension(), "");
            byte[] inBytes = await File.ReadAllBytesAsync(inFilePath);
            byte[] trimmedBytes = new byte[inBytes.Length];
            Array.Copy(outBytes, 0, trimmedBytes, 0, inBytes.Length);

            bool success = await Task.Run(() => CompareBytes(inBytes, trimmedBytes));
            return success;
        }

        public async Task<bool> VerifyEncryptedFileBytesAsync(string inFilePath, string outFilePath, string key, SecureCipherPipe sPipe)
        {
            byte[] fileBytes = await System.IO.File.ReadAllBytesAsync(outFilePath);
            // string encodingOutFile = await System.IO.File.ReadAllTextAsync(outFilePath);
            byte[] outBytes = sPipe.DecodeDecrpytBytes(fileBytes, key, sPipe.CMode2);
            // string outFileDecrypt = Path.GetFileName(outFilePath).Replace(cPipe.ZType.GetZipTypeExtension(), "").Replace("." + cPipe.PipeString, "").Replace(cPipe.EncodeType.GetEnCodingExtension(), "");
            byte[] inBytes = await File.ReadAllBytesAsync(inFilePath);
            byte[] trimmedBytes = new byte[inBytes.Length];
            Array.Copy(outBytes, 0, trimmedBytes, 0, inBytes.Length);

            bool success = await Task.Run(() => CompareBytes(inBytes, outBytes));
            return success;
        }

        public async Task<bool> VerifyEncryptedFileShaAsync(string inFilePath, string outFilePath, string key, string hash, CipherPipe cPipe)
        {
            // string encodingOutFile = await System.IO.File.ReadAllTextAsync(outFilePath);
            byte[] fileBytes = await System.IO.File.ReadAllBytesAsync(outFilePath);
            byte[] outBytes = cPipe.DecodeDecrpytBytes(fileBytes, key, hash, cPipe.EncodeType, cPipe.ZType, cPipe.KHash, cPipe.CMode2);
            
            // string outFileDecrypt = Path.GetFileName(outFilePath).Replace(cPipe.ZType.GetZipTypeExtension(), "").Replace("." + cPipe.PipeString, "").Replace(cPipe.EncodeType.GetEnCodingExtension(), "");
            byte[] inBytes = await File.ReadAllBytesAsync(inFilePath);
            byte[] trimmedBytes = new byte[inBytes.Length];
            Array.Copy(outBytes, 0, trimmedBytes, 0, inBytes.Length);

            bool shaSuccess = CompareSha512HashSum(inBytes, trimmedBytes);
            return shaSuccess;
        }

        public async Task<bool> VerifyEncryptedFileShaAsync(string inFilePath, string outFilePath, string key, SecureCipherPipe sPipe)
        {
            // string encodingOutFile = await System.IO.File.ReadAllTextAsync(outFilePath);
            byte[] fileBytes = await System.IO.File.ReadAllBytesAsync(outFilePath);
            byte[] outBytes = sPipe.DecodeDecrpytBytes(fileBytes, key, sPipe.CMode2);
            // string outFileDecrypt = Path.GetFileName(outFilePath).Replace(cPipe.ZType.GetZipTypeExtension(), "").Replace("." + cPipe.PipeString, "").Replace(cPipe.EncodeType.GetEnCodingExtension(), "");
            byte[] inBytes = await File.ReadAllBytesAsync(inFilePath);
            byte[] trimmedBytes = new byte[inBytes.Length];
            Array.Copy(outBytes, 0, trimmedBytes, 0, inBytes.Length);

            bool shaSuccess = CompareSha512HashSum(inBytes, trimmedBytes);
            return shaSuccess;
        }

        public bool CompareSha512HashSum(byte[] inBytes, byte[] outBytes)
        {
            string shaHashIn = Sha512Sum.Hash(inBytes);
            string shaHashOut = Sha512Sum.Hash(outBytes);
            return (shaHashIn.Equals(shaHashOut));
        }

        public bool CompareBytes(byte[] inBytes, byte[] outBytes)
        {
            if (inBytes != null && outBytes != null && inBytes.Length > 0 && outBytes.Length > 0)
            {
                if (Math.Abs(inBytes.LongLength - outBytes.LongLength) < 16)
                {
                    int divisor = (inBytes.LongLength > 50000000) ? 40 : 8;
                    long q = (long)(inBytes.LongLength / divisor);
                    for (long l = 0; l < (q); l++)
                    {
                        if (inBytes[l] != outBytes[l])
                            return false;
                    }
                    if (inBytes.LongLength > 32)
                    {
                        for (long k = inBytes.LongLength - q; k < (inBytes.LongLength - 16); k++)
                        {
                            if (inBytes[k] != outBytes[k])
                                return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        #endregion verify output file

    }
}
