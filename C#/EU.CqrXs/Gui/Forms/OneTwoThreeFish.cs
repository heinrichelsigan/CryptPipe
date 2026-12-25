using EU.CqrXs.Crypt.Cipher;
using EU.CqrXs.Crypt.EnDeCoding;
using EU.CqrXs.Crypt.Hash;
using EU.CqrXs.Gui.Helper;
using EU.CqrXs.Gui.Properties;
using EU.CqrXs.Gui.Sound;
using EU.CqrXs.Util;
using EU.CqrXs.Zip;
using System.Security.Cryptography;
using System.Text;


namespace EU.CqrXs.Gui.Forms
{

    /// <summary>
    /// OneTwoThreeFish is a demo form for a Blowfish, Twofish, Threefish encryption pipeline
    /// where every stage has a different key derived from hashed user key and hashed again for added security.
    /// </summary>
    public partial class OneTwoThreeFish : EncryptFormBase
    {

        protected internal CipherMode2 cmode2 = CipherMode2.CFB;
        protected internal CipherPipe? cPipe = null;

        protected internal CipherEnum[] fishesOrder = new CipherEnum[] { CipherEnum.BlowFish, CipherEnum.Fish2, CipherEnum.Fish2 };
        protected internal string simg = "";
        protected internal ToolStripMenuItem[] menuEncodings;
        ToolStripMenuItem[] mCipherModes = new List<ToolStripMenuItem>().ToArray();

        #region ctor and load

        /// <summary>
        /// Initializes a new instance of the <see cref="OneTwoThreeFish"/> class.
        /// </summary>
        /// <remarks>This constructor sets up the form and initializes its components.  It should be
        /// called when creating a new instance of the <see cref="OneTwoThreeFish"/> form.</remarks>
        public OneTwoThreeFish()
        {
            InitializeComponent();
            mCipherModes = new ToolStripMenuItem[] { menuCipherModeItemCBC, menuCipherModeItemCFB, menuCipherModeItemECB };


            tabControlWithHexDest.ReadOnly = true;
            buttonEncrypt.Click += new System.EventHandler(async (sender, e)
                => await Encrypt_Click(sender, e));
            buttonDecrypt.Click += new System.EventHandler(async (sender, e)
                => await Decrypt_Click(sender, e));
            buttonReset.Click += new System.EventHandler(async (sender, e)
                => await Reset_Click(sender, e));
            comboBoxEncoding.SelectedIndexChanged += new System.EventHandler(async (sender, e) =>
                await comboBoxEncoding_SelectedIndexChanged(sender, e));            
            comboBoxCompression.SelectedIndexChanged += new System.EventHandler(async (sender, e)
                => await ComboBoxCompression_SelectedIndexChanged(sender, e));
            groupBoxFiles.FileAdded += GroupBoxFilesAdded;
            groupBoxFiles.FileRequired += GroupBoxFileRequired;

            menuMainEncrypt.Click += new System.EventHandler(async (sender, e)
                => await Encrypt_Click(sender, e));
            menuMainDecrypt.Click += new System.EventHandler(async (sender, e)
                => await Decrypt_Click(sender, e));
            menuMainReset.Click += new System.EventHandler(async (sender, e)
                => await Reset_Click(sender, e));
            menuAbout.Click += new System.EventHandler(async (sender, e)
                => await menuAbout_Click(sender, e));
            menuHelpHelp.Click += new System.EventHandler(async (sender, e)
                => await menuHelp_Click(sender, e));

            menuOptionsModesComplex.Click += menuOptionsModesComplex_Click;
            menuOptionsModesSimple.Click += new System.EventHandler(async (sender, e)
                 => await menuOptionsModesSimple_Click(sender, e));
            menuOptionsModesAeadCipher.Click += menuMainFormAeadCipher_Click;
            menuOptionsModeZenMatrix.Click += menuOptionsModeZenMatrix_Click;

            menuVisualModesItemClassic.Click += menuVisualMode_Change;
            menuVisualModesItemDark.Click += menuVisualMode_Change;
            menuVisualModesItemSystem.Click += menuVisualMode_Change;

            foreach (var cipherModeItem in mCipherModes)
            {
                cipherModeItem.Click += menuCipherMode_Click;
            }

            menuEncodings = new ToolStripMenuItem[] { menuEncNone, menuEncBase16, menuEncHex16, menuEncHex32, menuEncBase32, menuEncBase64, menuEncUu, menuEncXx, menuEncAscii85 };
            foreach (ToolStripMenuItem encodingMenu in menuEncodings)
            {
                encodingMenu.Click += new System.EventHandler(async (sender, e) => await menuEncodingKind_Click(sender, e));
            }

            ToolStripMenuItem[] menuZips = new ToolStripMenuItem[] { zmenu7z, zmenuBZip2, zmenuGZip, zmenuZip, zmenuNone };
            foreach (var zipMenuItem in menuZips)
            {
                zipMenuItem.Click += new System.EventHandler(async (sender, e) => await menuCompression_Click(sender, e));
            }
           
            this.comboBoxCompression.Items.Clear();
            foreach (ZipType zipType in ZipTypeExtensions.GetZipTypes())
            {
                this.comboBoxCompression.Items.Add(zipType.ToString());
            }
            this.comboBoxCompression.SelectedItem = ZipType.None.ToString();            

            this.comboBoxEncoding.Items.Clear();
            foreach (EncodingType encodingType in EncodingTypesExtensions.GetEncodingTypes())
            {
                this.comboBoxEncoding.Items.Add(encodingType.ToString());
            }
            comboBoxEncoding.SelectedItem = EncodingType.Base64.ToString();
            
            this.comboBoxCipherModes.Items.Clear();
            this.comboBoxCipherModes.Items.Add("CBC");
            this.comboBoxCipherModes.Items.Add("CFB");            
            this.comboBoxCipherModes.Items.Add("ECB");
            this.comboBoxCipherModes.SelectedIndex = 1;


            comboBoxCipherModes.SelectedIndexChanged += comboCipherMode_Changed;

        }

        /// <summary>
        /// OneTwoThreeFish_Load - form load event
        /// </summary>
        /// <param name="sender"></param>
        /// <param name="e"></param>
        internal void OneTwoThreeFish_Load(object sender, EventArgs e)
        {
            this.labelInfoMessage.Visible = false;
            this.textBoxKey.Text = GetEmailFromRegistry();

            menuVisualModesItemClassic.Enabled = (Program.ColorMode != SystemColorMode.Classic);
            menuVisualModesItemSystem.Enabled = (Program.ColorMode != SystemColorMode.System);
            menuVisualModesItemDark.Enabled = (Program.ColorMode != SystemColorMode.Dark);

            menuCipherMode_Click(menuCipherModeItemECB, e);
            SetPictureBoxImage(groupBoxFiles.pictureBoxRunningPipe, Resources.BlankEncrypt_640x108, "", true);
            SetStatusLabelText(this.statusLabelMsg, $"{this.Name} started...");

            Hash_Click(sender, e);
        }

        #endregion ctor and load

        #region MenuCompressionEncodingZipHash

        protected internal async Task menuCompression_Click(object sender, EventArgs e) => await SetCompressionAsync((ToolStripMenuItem)sender, null);

        protected internal async Task ComboBoxCompression_SelectedIndexChanged(object sender, EventArgs e) => await SetCompressionAsync(null, comboBoxCompression.SelectedItem);

        /// <summary>
        /// SetCompression – sets compression type from menu or combobox
        /// </summary>
        /// <param name="mi">selected compression ToolStripMenuItem</param>
        /// <param name="comboItem">selected compression combobox item</param>
        protected internal async Task SetCompressionAsync(ToolStripMenuItem? mi = null, object? comboItem = null)
        {
            ZipType zipType = (mi != null) ? ZipTypeExtensions.GetZipType(mi.Name ?? "None") :
                (comboItem != null && !string.IsNullOrEmpty(comboItem.ToString())) ? ZipTypeExtensions.GetZipType(comboItem.ToString() ?? "None") :
                    ZipType.None;

            if (mi != null && mi.Checked && comboItem == null)
            {
                comboBoxCompression.SelectedItem = zipType.ToString();
                return;
            }

            zmenu7z.Checked = false;
            zmenuBZip2.Checked = false;
            zmenuGZip.Checked = false;
            zmenuZip.Checked = false;
            zmenuNone.Checked = false;

            if (mi != null && mi.Name != null &&
                (mi.Name.StartsWith("zmenu") && (mi.Name.EndsWith("7z") || mi.Name.EndsWith("BZip2") || mi.Name.EndsWith("Gzip") || mi.Name.EndsWith("Zip") || mi.Name.EndsWith("None"))))
            {
                mi.Checked = true;
                for (int i = 0; i < comboBoxCompression.Items.Count; i++)
                {
                    if (comboBoxCompression.Items[i] != null && comboBoxCompression.Items[i].ToString() == zipType.ToString())
                    {
                        comboBoxCompression.SelectedIndex = i;
                        break;
                    }
                }
            }

            if (mi == null && comboItem != null && !string.IsNullOrEmpty(comboItem.ToString()))
            {
                zipType = ZipTypeExtensions.GetZipType(comboItem.ToString() ?? "None");
                switch (zipType)
                {

                    case ZipType.GZip: zmenuGZip.Checked = true; break;
                    case ZipType.Zip: zmenuZip.Checked = true; break;
                    case ZipType.Z7:
                    case ZipType.BZip2: zmenuBZip2.Checked = true; break;
                    case ZipType.None:
                    default:
                        zmenuNone.Checked = true;
                        comboBoxCompression.SelectedItem = ZipType.None.ToString();
                        break;
                }
            }
            if (cPipe != null)
            {
                cPipe.ZType = zipType;
                await groupBoxFiles.pictureBoxRunningPipe.SetImageTagVisibleAsync(cPipe?.GenerateEncryptPipeImage());
            }
            SetInfoMessage($"ZipType {zipType.ToString()} set.", ToolTipIcon.Info, 1000);
        }

        /// <summary>
        /// GetZip - gets selected compression type
        /// </summary>
        /// <returns></returns>
        protected internal ZipType GetZip()
        {
            if (zmenu7z.Checked) return ZipType.Z7;
            if (zmenuBZip2.Checked) return ZipType.BZip2;
            if (zmenuGZip.Checked) return ZipType.GZip;
            if (zmenuZip.Checked) return ZipType.Zip;
            // if (zmenuEncNone.Checked) return ZipType.None;
            zmenuNone.Checked = true;
            comboBoxCompression.SelectedItem = ZipType.None.ToString();
            return ZipType.None;
        }

        protected internal async Task menuEncodingKind_Click(object sender, EventArgs e) => await SetEncodingAsync((ToolStripMenuItem)sender, null);

        protected internal async Task comboBoxEncoding_SelectedIndexChanged(object sender, EventArgs e) => await SetEncodingAsync(null, comboBoxEncoding.SelectedItem);

        /// <summary>
        /// SetEncoding - sets encoding type from menu or combobox
        /// </summary>
        /// <param name="mi">encoding ToolStripMenuItem</param>
        /// <param name="comboItem">selected encoding combobox item</param>
        protected internal async Task SetEncodingAsync(ToolStripMenuItem? mi = null, object? comboItem = null)
        {
            EncodingType encodingType = (mi != null) ? EncodingTypesExtensions.GetEncodingTypeFromString(mi.Name.Replace("menuEnc", "")) :
                (comboItem != null && !string.IsNullOrEmpty(comboItem.ToString())) ? EncodingTypesExtensions.GetEncodingTypeFromString(comboItem.ToString() ?? "None") :
                EncodingType.None;

            if (mi != null && mi.Checked && comboItem == null)
            {
                comboBoxEncoding.SelectedItem = encodingType.ToString();
                return;
            }

            foreach (ToolStripMenuItem item in menuEncodings)
            {
                item.Checked = false;
            }
            
            if (mi != null && mi.Name != null &&
                (mi.Name.StartsWith("menuEncBase") || mi.Name.StartsWith("menuEncHex") || mi.Name.StartsWith("menuEncUu") ||
                    mi.Name.StartsWith("menuEncNone") || mi.Name.StartsWith("menuEncXx") || mi.Name.StartsWith("menuEncAscii")))
            {
                mi.Checked = true;
                for (int i = 0; i < comboBoxEncoding.Items.Count; i++)
                {
                    if (comboBoxEncoding.Items[i] != null && comboBoxEncoding.Items[i].ToString() == encodingType.ToString())
                    {
                        comboBoxEncoding.SelectedIndex = i;
                        break;
                    }
                }
            }

            if (mi == null && comboItem != null && !string.IsNullOrEmpty(comboItem.ToString()))
            {
                encodingType = EncodingTypesExtensions.GetEncodingTypeFromString(comboItem.ToString() ?? "None");
                //bool wasChecked = false;
                //foreach (ToolStripMenuItem item in menuEncodings)
                //    if (item.Name.Contains(encodingType.ToString(), StringComparison.InvariantCultureIgnoreCase))
                //    {                       
                //        item.Checked = true; wasChecked = true; break;                       
                //    }
                //if (!wasChecked)
                //    menuEncBase64.Checked = true;

                switch (encodingType)
                {
                    case EncodingType.Base16: menuEncBase16.Checked = true; break;
                    case EncodingType.Hex16: menuEncHex16.Checked = true; break;
                    case EncodingType.Base32: menuEncBase32.Checked = true; break;
                    case EncodingType.Hex32: menuEncHex32.Checked = true; break;
                    case EncodingType.Uu: menuEncUu.Checked = true; break;
                    case EncodingType.Xx: menuEncXx.Checked = true; break;
                    case EncodingType.Ascii85: menuEncAscii85.Checked = true; break;
                    case EncodingType.None: menuEncNone.Checked = true; break;
                    case EncodingType.Base64:
                    default: menuEncBase64.Checked = true; break;
                }
            }
            if (cPipe != null)
            {
                cPipe.EncodeType = encodingType;
                await groupBoxFiles.pictureBoxRunningPipe.SetImageTagVisibleAsync(cPipe?.GenerateEncryptPipeImage());
            }
            await SetInfoMessageAsync($"Encoding {encodingType.ToString()} set.", ToolTipIcon.Info, 1000);
        }

        /// <summary>
        /// GetEncoding - gets selected encoding type
        /// </summary>
        /// <returns></returns>
        protected internal EncodingType GetEncoding()
        {
            //foreach (ToolStripMenuItem item in menuEncodings)
            //    if (item.Checked)
            //        return EncodingTypesExtensions.GetEncodingTypeFromString(item.Name.Replace("menuEnc", ""));
                            
            if (menuEncNone.Checked) return EncodingType.None;
            if (menuEncBase16.Checked) return EncodingType.Base16;
            if (menuEncHex16.Checked) return EncodingType.Hex16;
            if (menuEncBase32.Checked) return EncodingType.Base32;
            if (menuEncHex32.Checked) return EncodingType.Hex32;
            if (menuEncUu.Checked) return EncodingType.Uu;
            if (menuEncXx.Checked) return EncodingType.Xx;
            if (menuEncAscii85.Checked) return EncodingType.Ascii85;
            menuEncBase64.Checked = true;
            comboBoxEncoding.SelectedItem = EncodingType.Base64.ToString();
            return EncodingType.Base64;

        }


        protected internal void menuCipherMode_Click(object sender, EventArgs e)
        {
            int ix = 0;

            foreach (var cipherModeItem in mCipherModes)
                cipherModeItem.Checked = false;

            if (sender is ToolStripMenuItem mi && mi.Name != null &&
                (mi.Name.StartsWith("menuCipherModeItem") || mi.Name.StartsWith("menuMode")))
            {
                mi.Checked = true;
                string cipherModeString = mi.Name.Replace("menuCipherModeItem", "").Replace("menuMode", "");

                for (ix = 0; ix < comboBoxCipherModes.Items.Count; ix++)
                {
                    if (comboBoxCipherModes.Items[ix].ToString() == cipherModeString)
                        break;
                }
                comboBoxCipherModes.SelectedIndex = ix;

                CipherMode2 cmode2 = CipherModeExtensions.ParseText(cipherModeString);
                CipherMode cmode = cmode2.ToCipherMode();
                if (cPipe != null)
                {
                    cPipe.CMode2 = cmode2;
                    groupBoxFiles.pictureBoxRunningPipe.Image = cPipe?.GenerateEncryptPipeImage();
                    groupBoxFiles.pictureBoxRunningPipe.Visible = true;
                }
                SetInfoMessage($"CipherMode {cmode2.ToString()} set.", ToolTipIcon.Info, 2000);
            }
        }


        protected internal void comboCipherMode_Changed(object sender, EventArgs e)
        {
            switch (comboBoxCipherModes.SelectedItem)
            {
                case "CBC": menuCipherMode_Click(menuCipherModeItemCBC, e); return;
                case "ECB": menuCipherMode_Click(menuCipherModeItemECB, e); return;
                case "CFB": menuCipherMode_Click(menuCipherModeItemCFB, e); return;
                default: break;
            }
            switch (comboBoxCipherModes.Items[comboBoxCipherModes.SelectedIndex])
            {
                case "CBC": menuCipherMode_Click(menuCipherModeItemCBC, e); return;
                case "ECB": menuCipherMode_Click(menuCipherModeItemECB, e); return;
                case "CFB":
                default: menuCipherMode_Click(menuCipherModeItemCFB, e); break;
            }
        }


        public CipherMode2 GetCipherMode2()
        {
            foreach (var cipherModeItem in mCipherModes)
            {
                if (cipherModeItem.Checked)
                {
                    string cipherModeString = cipherModeItem.Name.Replace("menuCipherModeItem", "");
                    CipherMode2 cmode2 = CipherModeExtensions.ParseText(cipherModeString);
                    return cmode2;
                }
            }

            menuCipherModeItemECB.Checked = true;
            return CipherMode2.ECB;
        }



        #endregion MenuCompressionEncodingZipHash

        #region Key_Click Hash_Click SetPipeline_Click Hash_Pipe_Click

        /// <summary>
        /// pictureBoxKey_Click - fills key textbox with email from registry or standard fallback
        /// </summary>
        /// <param name="sender">object sender</param>
        /// <param name="e">EventArgs e</param>
        protected internal void pictureBoxKey_Click(object sender, EventArgs e)
        {
            this.textBoxKey.Text = GetEmailFromRegistry();
        }

        /// <summary>
        /// Event fired, when text in textbox key changed, when leaving cursor and stopped editing
        /// </summary>
        /// <param name="sender">object sender</param>
        /// <param name="e">EventArgs e</param>
        protected internal void textBoxKey_TextChanged(object sender, EventArgs e)
        {
            Hash_Click(sender, e);
        }


        /// <summary>
        /// GetOneTwoThreeFishOrder returns the order of 1-2-3-fish dependent on secure key
        /// </summary>
        /// <param name="key"><see cref="string"/> secure key</param>
        /// <returns>a combination of <see cref="CipherEnum.BlowFish"/>, <see cref="CipherEnum.Fish2"/> and <see cref="CipherEnum.Fish3"/>  </returns>
        protected internal CipherEnum[] GetOneTwoThreeFishOrder(string key)
        {
            byte[] keyBytes = Encoding.UTF8.GetBytes(key);
            ulong ul = 0;
            foreach (byte b in keyBytes)
            {
                ul += (uint)b;
            }
            switch (ul % 6)
            {
                case 0: break;
                case 1: return new CipherEnum[] { CipherEnum.BlowFish, CipherEnum.Fish3, CipherEnum.Fish2 };
                case 2: return new CipherEnum[] { CipherEnum.Fish2, CipherEnum.BlowFish, CipherEnum.Fish3 };
                case 3: return new CipherEnum[] { CipherEnum.Fish2, CipherEnum.Fish3, CipherEnum.BlowFish };
                case 4: return new CipherEnum[] { CipherEnum.Fish3, CipherEnum.BlowFish, CipherEnum.Fish2 };
                case 5: return new CipherEnum[] { CipherEnum.Fish3, CipherEnum.Fish2, CipherEnum.BlowFish };
                default: break;
            }

            return new CipherEnum[] { CipherEnum.BlowFish, CipherEnum.Fish2, CipherEnum.Fish3 };
        }

        /// <summary>
        /// Hash_Click - generates hash from key
        /// </summary>
        /// <param name="sender">object sender</param>
        /// <param name="e">EventArgs e</param>
        protected internal void Hash_Click(object sender, EventArgs e)
        {
            if (!string.IsNullOrEmpty(this.textBoxKey.Text))
            {
                string metaHash = KeyHash.OpenBSDCrypt.Hash(this.textBoxKey.Text);
                this.textBoxHash1.Text = metaHash;
                this.textBoxHashHash1.Text = KeyHash.BCrypt.Hash(metaHash);
                metaHash = KeyHash.TupleHash.Hash(this.textBoxKey.Text);
                this.textBoxHash2.Text = metaHash;
                this.textBoxHashHash2.Text = KeyHash.SCrypt.Hash(metaHash);
                metaHash = KeyHash.Sha384.Hash(this.textBoxKey.Text);
                this.textBoxHash3.Text = metaHash;
                this.textBoxHashHash3.Text = KeyHash.Whirlpool.Hash(metaHash);


                fishesOrder = GetOneTwoThreeFishOrder(this.textBoxKey.Text);
                cPipe = new CipherPipe(fishesOrder, 3, GetEncoding(), GetZip());
                this.textBoxPipe.Text = "";
                foreach (CipherEnum cipher in cPipe.InPipe)
                {
                    this.textBoxPipe.Text += cipher.ToString() + ";";
                }
                SetPictureBoxImage(groupBoxFiles.pictureBoxRunningPipe, cPipe.GenerateEncryptPipeImage());
            }
        }

        /// <summary>
        /// pictureBoxDelete_Click - clears pipeline textbox
        /// </summary>
        /// <param name="sender">object sender</param>
        /// <param name="e">EventArgs e</param>
        private void pictureBoxDelete_Click(object sender, EventArgs e)
        {
            this.textBoxPipe.Text = "";
            if (cPipe != null)
            {
                cPipe.InPipe = Array.Empty<CipherEnum>();

                SetPictureBoxImage(groupBoxFiles.pictureBoxRunningPipe, cPipe.GenerateEncryptPipeImage(), "", true);
            }
            else
                SetPictureBoxImage(groupBoxFiles.pictureBoxRunningPipe, Properties.Resources.BlankEncrypt_640x108, "", true);
        }

        /// <summary>
        /// Hash_Pipe_Click - creates pipeline from hash
        /// </summary>
        /// <param name="sender">object sender</param>
        /// <param name="e">EventArgs e</param>
        protected internal void Hash_Pipe_Click(object sender, EventArgs e)
        {
            if (string.IsNullOrEmpty(this.textBoxKey.Text))
            {
                SetInfoMessage("Key is empty!", ToolTipIcon.Warning, 2000);
                return;
            }

            cmode2 = GetCipherMode2();
            this.textBoxPipe.Text = string.Empty;
            Hash_Click(sender, e);
        }

        /// <summary>
        /// SetPipeline_Click - creates pipeline from key
        /// </summary>
        /// <param name="sender">object sender</param>
        /// <param name="e">EventArgs e</param>
        protected internal void SetPipeline_Click(object sender, EventArgs e)
        {
            if (string.IsNullOrEmpty(this.textBoxKey.Text))
            {
                SetInfoMessage("Key is empty!", ToolTipIcon.Warning, 2000);
                return;
            }

            cmode2 = GetCipherMode2();
            this.textBoxPipe.Text = string.Empty;            
            Hash_Click(sender, e);            
        }

        /// <summary>
        /// RandomText_Click - fills source textbox with random fortune text
        /// </summary>
        /// <param name="sender">object sender</param>
        /// <param name="e">EventArgs e</param>
        protected internal void RandomText_Click(object sender, EventArgs e)
        {
            string[] fortunes = ResReader.GetFortunes();
            if (fortunes.Length > 0)
            {
                Random rand = new Random(DateTime.Now.Millisecond + DateTime.Now.Second);
                int rIdx = rand.Next(0, fortunes.Length - 1);
                this.tabControlWithHexSrc.Text = fortunes[rIdx];
            }
        }

        /// <summary>
        /// Reset_Click - resets all fields to default
        /// </summary>
        /// <param name="sender">object sender</param>
        /// <param name="e">EventArgs e</param>
        protected internal async Task Reset_Click(object sender, EventArgs e)
        {
            this.textBoxHash3.Text = string.Empty;
            this.textBoxKey.Text = string.Empty;
            this.textBoxPipe.Text = string.Empty;
            this.tabControlWithHexSrc.Text = string.Empty;
            this.tabControlWithHexDest.Text = string.Empty;
            cPipe = null;
            await this.groupBoxFiles.ResetPictureBoxFilesAsync(sender, e);

            await this.SetEncodingAsync(menuEncBase64);
            await this.SetCompressionAsync(null, "None");
            this.menuCipherMode_Click(menuCipherModeItemCFB, e);
            await this.statusLabelSource.SetTextAsync("");
            await this.statusLabelDestination.SetTextAsync("");
            await this.statusLabelMsg.SetTextAsync("");
            await SetInfoMessageAsync("reset", ToolTipIcon.Info, 6000);

        }

        #endregion ButtonPictureBoxClickEvents

        #region EncryptDecrypt_Click

        /// <summary>
        /// Encrypt_Click - encrypts text or file with given key, hash, zip and encoding
        /// </summary>
        /// <param name="sender"></param>
        /// <param name="e"></param>
        protected internal async Task Encrypt_Click(object sender, EventArgs e)
        {
            if (string.IsNullOrEmpty(this.textBoxKey.Text))
            {
                SetInfoMessage("Key is empty!", ToolTipIcon.Warning, 2000);
                return;
            }
            if (string.IsNullOrEmpty(this.textBoxHash3.Text))
            {
                Hash_Click(sender, e);
            }

            Icon iconSandClock = new Icon(Properties.Resources.icon_sandclock, new Size(60, 60));
            if (string.IsNullOrEmpty(this.textBoxPipe.Text) && this.warnOnEmptyPipeToolStripMenuItem.Checked)
            {
                string warnMsg = $"No encryption pipe is set, do you want to {GetEncoding()} encode only?";
                if (GetEncoding() == EncodingType.None && GetZip() == ZipType.None)
                    warnMsg = "Neither pipe, nor zip, nor encoding is set, encrypt will transform nothing.";

                DialogResult result = MessageBox.Show(this, warnMsg, "Warning", MessageBoxButtons.OKCancel, MessageBoxIcon.Question);
                if (result == DialogResult.Cancel)
                    return;
            }
            cmode2 = GetCipherMode2();
            fishesOrder = GetOneTwoThreeFishOrder(this.textBoxKey.Text);            
            cPipe = new CipherPipe(fishesOrder, Constants.PIPE_MAX_LEN, GetEncoding(), GetZip());

            await groupBoxFiles.pictureBoxRunningPipe.SetImageTagVisibleAsync(cPipe.GenerateEncryptPipeImage());

            DateTime start = DateTime.Now;
            if (!string.IsNullOrEmpty(this.tabControlWithHexSrc.Text))
            {
                cmode2 = GetCipherMode2();
                this.tabControlWithHexDest.Text = "";
                Cursor.Current = new Cursor(iconSandClock.Handle);
                await SetInfoMessageAsync("Starting encryption plain text", ToolTipIcon.Info, -1);
                try
                {
                    await this.statusLabelSource.SetTextAsync($"source chars: {tabControlWithHexSrc.Text.Length}");
                    if (menuEncNone.Checked && (fishesOrder.Length > 0 || GetZip() != ZipType.None))
                        await SetEncodingAsync(menuEncBase64);
                    byte[] intermediateBytes = GetZip().Zip(System.Text.Encoding.UTF8.GetBytes(this.tabControlWithHexSrc.Text));
                    string metaHash = KeyHash.OpenBSDCrypt.Hash(this.textBoxKey.Text);
                    intermediateBytes = CipherPipe.EncryptBytesFast(
                        intermediateBytes,
                        fishesOrder[0],
                        metaHash,
                        KeyHash.BCrypt.Hash(metaHash),
                        KeyHash.BCrypt,
                        cmode2);
                    
                    metaHash = KeyHash.TupleHash.Hash(this.textBoxKey.Text);
                    intermediateBytes = CipherPipe.EncryptBytesFast(
                        intermediateBytes,
                        fishesOrder[1],
                        metaHash, 
                        KeyHash.SCrypt.Hash(metaHash),
                        KeyHash.SCrypt,
                        cmode2);
                    
                    metaHash = KeyHash.Sha384.Hash(this.textBoxKey.Text);
                    intermediateBytes = CipherPipe.EncryptBytesFast(
                        intermediateBytes,
                        fishesOrder[2],
                        metaHash, 
                        KeyHash.Whirlpool.Hash(metaHash),
                        KeyHash.Whirlpool,
                        cmode2);


                    string encrypted = GetEncoding().EnCode(intermediateBytes);
                    this.tabControlWithHexDest.Text = encrypted;
                    await this.statusLabelDestination.SetTextAsync($"destination chars: {this.tabControlWithHexDest.Text.Length}");
                    await SetInfoMessageAsync("1-2-3 fish finished", ToolTipIcon.Info, 5000);
                }
                catch (Exception ex)
                {
                    Area23Log.LogOriginMsgEx("EncryptForm", "Decrypt_Click", ex);
                    SetInfoMessage(ex.GetType().Name + ": " + ex.Message.ToString(), ToolTipIcon.Error, 4000);
                }
                finally
                {
                    Cursor.Current = DefaultCursor;
                }
            }
            if (!string.IsNullOrEmpty(groupBoxFiles.labelFileIn.Text) && !groupBoxFiles.labelFileIn.Text.StartsWith("["))
            {
                string fileName = FileMatches();
                if (string.IsNullOrEmpty(fileName))
                {
                    if (string.IsNullOrEmpty(this.tabControlWithHexSrc.Text))
                    {
                        await SetInfoMessageAsync("No file found to encrypt", ToolTipIcon.Warning, 6000);
                        await this.statusLabelSource.SetTextAsync("No file found to encrypt");
                    }
                    return;
                }

                if (this.warnOnDoubleZippingToolStripMenuItem.Checked && Path.GetExtension(fileName).IsCompressedFile() && GetZip() != ZipType.None)
                {
                    DialogResult dresult = MessageBox.Show(this, "Zip an already compressed file twice?", "Double zip warning", MessageBoxButtons.YesNo, MessageBoxIcon.Warning);
                    if (dresult == DialogResult.No)
                        return;
                }

                await SetInfoMessageAsync("Starting encryption for file " + groupBoxFiles.labelFileIn.Text, ToolTipIcon.Info, -1);
                cmode2 = GetCipherMode2();
                Cursor.Current = new Cursor(iconSandClock.Handle);
                try
                {
                    byte[] fileBytes = await System.IO.File.ReadAllBytesAsync(fileName);
                    byte[] intermediateBytes = (GetZip() == ZipType.None) ? fileBytes : GetZip().Zip(fileBytes);
                    
                    string metaHash = KeyHash.OpenBSDCrypt.Hash(this.textBoxKey.Text);
                    intermediateBytes = CipherPipe.EncryptBytesFast(
                        intermediateBytes,
                        fishesOrder[0],
                        metaHash,
                        KeyHash.BCrypt.Hash(metaHash),
                        KeyHash.BCrypt,
                        cmode2);

                    metaHash = KeyHash.TupleHash.Hash(this.textBoxKey.Text);
                    intermediateBytes = CipherPipe.EncryptBytesFast(
                        intermediateBytes,
                        fishesOrder[1],
                        metaHash,
                        KeyHash.SCrypt.Hash(metaHash),
                        KeyHash.SCrypt,
                        cmode2);

                    metaHash = KeyHash.Sha384.Hash(this.textBoxKey.Text);
                    intermediateBytes = CipherPipe.EncryptBytesFast(
                        intermediateBytes,
                        fishesOrder[2],
                        metaHash,
                        KeyHash.Whirlpool.Hash(metaHash),
                        KeyHash.Whirlpool,
                        cmode2);

                    byte[] encodedBytes = System.Text.Encoding.UTF8.GetBytes(GetEncoding().EnCode(intermediateBytes));

                    string outFilePath = (fileName + GetZip().GetZipTypeExtension() + ".123fish" + GetEncoding().GetEnCodingExtension());

                    Cursor.Current = new Cursor(iconSandClock.Handle);
                    await this.statusLabelMsg.SetTextAsync("encryption time: " + DateTime.Now.Subtract(start).ToString());
                    await SetInfoMessageAsync("1-2-3 fish encrypted", ToolTipIcon.Info, -1);

                    bool saved = (menuFileSettingsItemAutomaticallySaveToTemp.Checked) ?
                                SaveBytesNoDialog(encodedBytes, ref outFilePath) :
                                SaveBytesDialog(encodedBytes, ref outFilePath);
                    if (saved)
                    {
                        string outFileName = Path.GetFileName(outFilePath);
                        // bool isVerified = true;
                        
                        await groupBoxFiles.labelOutputFile.SetTextVisibleAsync(outFileName, true);

                        HashFiles.Add(outFilePath);

                        Cursor.Current = DefaultCursor;
                    }
                    else
                    {
                        await SetInfoMessageAsync("Saving file canceled by user", ToolTipIcon.Warning, 3000);
                    }
                }
                catch (Exception ex)
                {
                    await SetInfoMessageAsync(ex.GetType().Name + ": " + ex.Message.ToString(), ToolTipIcon.Error, 5000);
                }

                Cursor.Current = DefaultCursor;
            }

            await this.statusLabelMsg.SetTextAsync("total time: " + DateTime.Now.Subtract(start).ToString());

        }

        public string FileMatches()
        {
            foreach (string file in HashFiles)
            {
                if (!string.IsNullOrEmpty(file) && System.IO.File.Exists(file) &&
                    groupBoxFiles.labelFileIn != null && Path.GetFileName(file) == groupBoxFiles.labelFileIn.Text &&
                        groupBoxFiles.pictureBoxFileIn.Tag != null && groupBoxFiles.pictureBoxFileIn.Tag.ToString() == file)
                    return file;
            }
            return string.Empty;
        }

        /// <summary>
        /// Decrypt_Click - decrypts text or file with given key, hash, zip and encoding
        /// </summary>
        /// <param name="sender"></param>
        /// <param name="e"></param>
        protected internal async Task Decrypt_Click(object sender, EventArgs e)
        {
            if (string.IsNullOrEmpty(this.textBoxKey.Text))
            {
                await SetInfoMessageAsync("Key is empty!", ToolTipIcon.Warning, -1);
                return;
            }
            if (string.IsNullOrEmpty(this.textBoxHash3.Text))
                Hash_Click(sender, e);

            DateTime start = DateTime.Now;

            Icon iconSandClock = new Icon(Properties.Resources.icon_sandclock, new Size(60, 60));

            fishesOrder = GetOneTwoThreeFishOrder(this.textBoxKey.Text);                       
            cPipe = new CipherPipe(fishesOrder, Constants.PIPE_MAX_LEN, GetEncoding(), GetZip());
            // SetPictureBoxImage(groupBoxFiles.pictureBoxRunningPipe, cPipe.GenerateDecryptPipeImage());
            await this.groupBoxFiles.pictureBoxRunningPipe.SetImageTagVisibleAsync(cPipe.GenerateDecryptPipeImage());            

            if (!string.IsNullOrEmpty(this.tabControlWithHexSrc.Text))
            {
                this.tabControlWithHexDest.Text = "";
                Cursor.Current = new Cursor(iconSandClock.Handle);
                await SetInfoMessageAsync("Starting decryption of cipher text", ToolTipIcon.Info, -1);

                cmode2 = GetCipherMode2();
                try
                {
                    await this.statusLabelSource.SetTextAsync($"source chars: {tabControlWithHexSrc.Text.Length}");
                    if (menuEncNone.Checked && (fishesOrder.Length > 0 || GetZip() != ZipType.None))
                        await SetEncodingAsync(menuEncBase64);

                    byte[] intermediateBytes = GetEncoding().DeCode(this.tabControlWithHexSrc.Text);

                    string metaHash = KeyHash.Sha384.Hash(this.textBoxKey.Text);
                    intermediateBytes = CipherPipe.DecryptBytesFast(
                        intermediateBytes,
                        fishesOrder[2],
                        metaHash,
                        KeyHash.Whirlpool.Hash(metaHash),
                        KeyHash.Whirlpool,
                        cmode2);

                    metaHash = KeyHash.TupleHash.Hash(this.textBoxKey.Text);
                    intermediateBytes = CipherPipe.DecryptBytesFast(
                        intermediateBytes,
                        fishesOrder[1],
                        metaHash,
                        KeyHash.SCrypt.Hash(metaHash),
                        KeyHash.SCrypt,
                        cmode2);

                    metaHash = KeyHash.OpenBSDCrypt.Hash(this.textBoxKey.Text);
                    intermediateBytes = CipherPipe.DecryptBytesFast(
                        intermediateBytes,
                        fishesOrder[0],
                        metaHash,
                        KeyHash.BCrypt.Hash(metaHash),
                        KeyHash.BCrypt,
                        cmode2);

                    intermediateBytes = GetZip().Unzip(intermediateBytes);
                    string decrypted = System.Text.Encoding.UTF8.GetString(intermediateBytes);

                    this.tabControlWithHexDest.Text = decrypted;
                    await SetInfoMessageAsync("Decryption finished", ToolTipIcon.Info, 6000);
                    await this.statusLabelDestination.SetTextAsync($"destination chars: {this.tabControlWithHexDest.Text.Length}");
                }
                catch (Exception ex)
                {
                    Area23Log.LogOriginMsgEx("EncryptForm", "Decrypt_Click", ex);
                    SetInfoMessage(ex.GetType().Name + ": " + ex.Message.ToString(), ToolTipIcon.Error, 4000);
                }
                finally
                {
                    Cursor.Current = DefaultCursor;
                }
            }
            if (!string.IsNullOrEmpty(groupBoxFiles.labelFileIn.Text) && !groupBoxFiles.labelFileIn.Text.StartsWith("["))
            {
                string fileName = FileMatches();
                if (string.IsNullOrEmpty(fileName))
                {
                    await SetInfoMessageAsync("No file found to decrypt", ToolTipIcon.Warning, 6000);
                    await this.statusLabelSource.SetTextAsync("No file found to decrypt");
                    return;
                }

                cmode2 = GetCipherMode2();
                Cursor.Current = new Cursor(iconSandClock.Handle);
                await SetInfoMessageAsync("Starting decryption file " + groupBoxFiles.labelFileIn.Text, ToolTipIcon.Info, -1);

                try
                {
                    byte[] fileBytes = await System.IO.File.ReadAllBytesAsync(fileName);
                    byte[] intermediateBytes = GetEncoding().DeCode(System.Text.Encoding.UTF8.GetString(fileBytes));
                    string metaHash = KeyHash.Sha384.Hash(this.textBoxKey.Text);
                    intermediateBytes = CipherPipe.DecryptBytesFast(
                        intermediateBytes,
                        fishesOrder[2],
                        metaHash,
                        KeyHash.Whirlpool.Hash(metaHash),
                        KeyHash.Whirlpool,
                        cmode2);

                    metaHash = KeyHash.TupleHash.Hash(this.textBoxKey.Text);
                    intermediateBytes = CipherPipe.DecryptBytesFast(
                        intermediateBytes,
                        fishesOrder[1],
                        metaHash,
                        KeyHash.SCrypt.Hash(metaHash),
                        KeyHash.SCrypt,
                        cmode2);


                    metaHash = KeyHash.OpenBSDCrypt.Hash(this.textBoxKey.Text);
                    intermediateBytes = CipherPipe.DecryptBytesFast(
                        intermediateBytes,
                        fishesOrder[0],
                        metaHash,
                        KeyHash.BCrypt.Hash(metaHash),
                        KeyHash.BCrypt,
                        cmode2);

                    byte[] outBytes = GetZip().Unzip(intermediateBytes);

                    string outFileDecrypt = fileName.Replace(".123fish", "").Replace(GetEncoding().GetEnCodingExtension(), "");

                    bool saved = (menuFileSettingsItemAutomaticallySaveToTemp.Checked) ?
                                SaveBytesNoDialog(outBytes, ref outFileDecrypt) :
                                SaveBytesDialog(outBytes, ref outFileDecrypt);
                    if (saved)
                    {
                        HashFiles.Add(outFileDecrypt);
                        await groupBoxFiles.pictureBoxFileOut.SetImageTagVisibleAsync(outFileDecrypt.GetImageThumbnailFromFile(), outFileDecrypt, true);
                        await groupBoxFiles.labelOutputFile.SetTextVisibleAsync(Path.GetFileName(outFileDecrypt), true);
                        await SetInfoMessageAsync("file decrypted", ToolTipIcon.Info, -1);
                    }
                    else
                        await SetInfoMessageAsync("Saving file canceled by user", ToolTipIcon.Warning, 6000);
                }
                catch (Exception ex)
                {
                    await SetInfoMessageAsync(ex.GetType().Name + ": " + ex.Message.ToString(), ToolTipIcon.Error, 8000);
                }
                finally
                {
                    Cursor.Current = DefaultCursor;
                }
            }

            await this.statusLabelMsg.SetTextAsync("Time: " + DateTime.Now.Subtract(start).ToString());
        }

        #endregion EncryptDecrypt_Click        

        //TODO: DragNDrop moved to GroupBoxFiles
        #region DragNDrop

        /// <summary>
        /// DragEnterOver - handles drag enter and drag over events
        /// </summary>
        /// <param name="files"></param>
        /// <param name="dragNDropState"></param>
        /// <param name="e">DragEventArgs e</param>
        public override void DragEnterOver(string[] files, DragNDropState dragNDropState, System.Windows.Forms.DragEventArgs e)
        {
            lock (_Lock)
            {
                if (dragNDropState == DragNDropState.DragEnter)
                    e.Effect = DragDropEffects.Copy;
                if (dragNDropState != DragNDropState.DragLeave)
                    isDragMode = true;

                _dragDropEffect = e.Effect;
                if (e.Effect != System.Windows.Forms.DragDropEffects.None)
                {
                    string textSet = Path.GetFileName(files[0]) ?? files[0] ?? "";
                    textSet += dragNDropState.ToString() + ": " + _dragDropEffect;
                    SetGBoxText(this.groupBoxFiles, textSet);
                }

                if (NormalCursor == null || NoDropCursor == null)
                {
                    Icon iconFileWork = new Icon(Properties.Resources.icon_file_working, new Size(32, 32));
                    Icon iconFileWarn = new Icon(Properties.Resources.icon_file_warning, new Size(32, 32));
                    NormalCursor = new Cursor(iconFileWork.Handle);
                    NoDropCursor = new Cursor(iconFileWarn.Handle);
                }

                Cursor.Current = (isDragMode) ? NormalCursor : NoDropCursor;
            }
        }

        #endregion DragNDrop

        #region file loading and saving ops

        public virtual void GroupBoxFilesAdded(object sender, Area23EventArgs<string> fileToAddArgs)
        {
            string fileToAdd = "";
            if (fileToAddArgs != null && ((fileToAdd = fileToAddArgs.GenericTData.ToString()) != null))
            {
                FileAddedAction(fileToAdd);
            }
        }

        public virtual void GroupBoxFileRequired(object sender, EventArgs e)
        {
            menuFileOpen_Click(sender, e);
        }

        /// <summary>
        /// FileAddedAction is called, when a file was opened 
        /// either by Menu Main -> Open
        /// or dragged into the file groupbox of the WinForm
        /// </summary>
        /// <param name="fileName"></param>
        internal void FileAddedAction(string fileName)
        {
            FileInfo fi = new FileInfo(fileName);
            if (fi.Exists && fi.Length > 0)
            {
                this.tabControlWithHexSrc.Text = string.Empty;
                this.tabControlWithHexDest.Text = string.Empty;
                SetGBoxText(this.groupBoxFiles, "Files Group Box");

                groupBoxFiles.pictureBoxFileIn.Image = fileName.GetImageThumbnailFromFile();
                groupBoxFiles.pictureBoxFileIn.Tag = fileName;
                groupBoxFiles.labelFileIn.Text = Path.GetFileName(fileName);

                _dragDropEffect = System.Windows.Forms.DragDropEffects.None;
                isDragMode = false;

                Task.Run(() => IPlayable.PlaySoundFromResource("sound_arrow"));

                HashFiles = new HashSet<string>();
                HashFiles.Add(fileName);

                if (fi.Length > 1048576)
                    SetStatusLabelText(this.statusLabelSource, $"FileSize: {(fi.Length / 1048576)} MB");
                else if (fi.Length > 2048)
                    SetStatusLabelText(this.statusLabelSource, $"FileSize: {(fi.Length / 1024)} kb");
                else SetStatusLabelText(this.statusLabelSource, $"FileSize: {fi.Length} bytes");

                if (menuItemCreatePipeSettingsFromFileName.Checked)
                {
                    cPipe = GetCPipeFromFileName(fileName);
                    if (cPipe != null)
                    {                       
                        ToolStripMenuItem[] menuZips = new ToolStripMenuItem[] { zmenu7z, zmenuBZip2, zmenuGZip, zmenuZip, zmenuNone };
                        ToolStripMenuItem[] menuEncodings = new ToolStripMenuItem[] { menuEncNone, menuEncBase16, menuEncHex16, menuEncHex32, menuEncBase32, menuEncBase64, menuEncUu, menuEncAscii85 };

                        foreach (var miEnc in menuEncodings)
                        {
                            if (miEnc.Name.Replace("menuEnc", "").Equals(cPipe.EncodeType.ToString(), StringComparison.CurrentCultureIgnoreCase) ||
                                miEnc.Text.Equals(cPipe.EncodeType.ToString(), StringComparison.CurrentCultureIgnoreCase))
                            {
                                SetEncodingAsync((ToolStripMenuItem)miEnc, null).ConfigureAwait(true);
                                break;
                            }
                        }
                        foreach (var miZip in menuZips)
                        {
                            if (miZip.Name.Replace("zmenu", "").Equals(cPipe.ZType.ToString(), StringComparison.CurrentCultureIgnoreCase) ||
                               miZip.Text.Equals(cPipe.ZType.ToString(), StringComparison.CurrentCultureIgnoreCase))
                            {
                                SetCompressionAsync((ToolStripMenuItem)miZip, null).ConfigureAwait(true);
                                break;
                            }
                        }

                        this.textBoxPipe.Text = "";
                        foreach (CipherEnum cipher in cPipe.InPipe)
                            this.textBoxPipe.Text += cipher.ToString() + ";";
                        
                        SetPictureBoxImage(groupBoxFiles.pictureBoxRunningPipe, cPipe.GenerateEncryptPipeImage());
                    }
                }

            }
        }

        #endregion file loading and saving ops

        #region HelpOpenSave

        protected internal override void menuVisualMode_Change(object sender, EventArgs e)
        {
            menuVisualModesItemClassic.Checked = false;
            menuVisualModesItemDark.Checked = false;
            menuVisualModesItemSystem.Checked = false;
            base.menuVisualMode_Change(sender, e);
        }

        protected internal override async Task menuHelp_Click(object sender, EventArgs e)
        {
            await base.menuHelp_Click(sender, e);
        }


        /// <summary>
        /// Shows a new encrypt form classic on menu new
        /// </summary>
        /// <param name="sender"></param>
        /// <param name="e"></param>
        /// <returns></returns>
        protected internal virtual async Task menuFileNew_Click(object sender, EventArgs e)
        {
            //EncryptForm encryptForm = new EncryptForm();
            //DialogResult result = await encryptForm.ShowDialogAsync();
            //if (result == DialogResult.Cancel || result == DialogResult.No || result == DialogResult.Abort ||
            //    result == DialogResult.Ignore)
            //{
            //    try { encryptForm.Close(); } catch { }
            //}
        }

        /// <summary>
        /// menuFileOpen_Click opens a file dialog to select a file to encrypt/decrypt
        /// </summary>
        /// <param name="sender">object sender</param>
        /// <param name="e">EventArgs e</param>
        internal void menuFileOpen_Click(object sender, EventArgs e)
        {
            // this.groupBoxFiles.pictureBoxRunningPipe.Image = Resources.BlankEncrypt_640x108;
            OpenFileDialog dialog = new OpenFileDialog();
            dialog.Title = "Open File";
            dialog.CheckFileExists = true;
            dialog.CheckPathExists = true; ;
            dialog.RestoreDirectory = true;
            DialogResult result = dialog.ShowDialog();
            if (result == DialogResult.OK && !string.IsNullOrEmpty(dialog.FileName) && System.IO.File.Exists(dialog.FileName))
            {
                FileAddedAction(dialog.FileName);
            }
            else
            {
                SetInfoMessage("Opening file canceled.", ToolTipIcon.Warning, 2000);
            }
        }

        /// <summary>
        /// SaveBytesDialog saves byte array to file with save file dialog 
        /// </summary>
        /// <param name="fileBytes">byte array to save</param>
        /// <param name="outFilePath">ref will be returned; calculated outFilePath</param>
        /// <returns>true if saved, false if not saved</returns>
        internal bool SaveBytesDialog(byte[] fileBytes, ref string outFilePath)
        {
            // this.pictureBoxRunningPipe.Visible = false;
            SaveFileDialog dialog = new SaveFileDialog();
            outFilePath = outFilePath ?? string.Empty;
            if (fileBytes != null && fileBytes.Length > 0)
            {
                dialog.Title = "Save File";
                dialog.CheckPathExists = true;
                dialog.RestoreDirectory = true;
                dialog.SupportMultiDottedExtensions = true;
                dialog.AddExtension = true;
                dialog.FileName = Path.GetFileName(outFilePath);
                dialog.DefaultExt = Path.GetExtension(outFilePath);
                DialogResult result = dialog.ShowDialog();
                {
                    outFilePath = dialog.FileName;
                    try
                    {
                        File.WriteAllBytes(outFilePath, fileBytes);
                    }
                    catch (Exception ex)
                    {
                        Area23Log.LogOriginMsgEx(this.Name, $"Exception in SaveBytesDialog for file: \"{outFilePath}\".\n", ex);
                        return false;
                    }
                    FileInfo fi = new FileInfo(outFilePath);
                    if (fi.Exists && fi.Length > 0)
                    {
                        if (fi.Length > 1048576)
                            SetStatusLabelText(this.statusLabelDestination, $"FileSize: {(fi.Length / 1048576)} MB");
                        else if (fi.Length > 2048)
                            SetStatusLabelText(this.statusLabelDestination, $"FileSize: {(fi.Length / 1024)} kb");
                        else SetStatusLabelText(this.statusLabelDestination, $"FileSize: {fi.Length} bytes");
                    }

                    return true;
                }
            }
            return false;
        }

        /// <summary>
        /// SaveBytesNoDialog saves byte array to file in temporary directory
        /// </summary>
        /// <param name="fileBytes">byte array to save</param>
        /// <param name="outFilePath">ref will be returned; calculated outFilePath</param>
        /// <returns>true if saved, false if not saved</returns>
        internal bool SaveBytesNoDialog(byte[] fileBytes, ref string outFilePath)
        {
            bool written = false;
            int writeCnt = 0;
            outFilePath = outFilePath ?? string.Empty;
            
            if (fileBytes != null && fileBytes.Length > 0)
            {
                while (!written && writeCnt < 5)
                {
                    switch (writeCnt++)
                    {
                        case 0:
                            outFilePath = Path.Combine(Area23Log.TempDir, Path.GetFileName(outFilePath));
                            break;
                        case 1:
                            outFilePath = Path.Combine(Area23Log.TempDir, "D" + Path.GetFileName(outFilePath));
                            break;
                        default:
                            RandomName rname = new RandomName();
                            outFilePath = Path.Combine(Area23Log.TempDir, rname.GetNewString(), Path.GetExtension(outFilePath));
                            break;
                    }
                    
                    try
                    {
                        File.WriteAllBytes(outFilePath, fileBytes);
                        written = true;
                    }
                    catch (Exception ex)
                    {
                        Area23Log.LogOriginMsgEx(this.Name, $"Exception in SaveBytesDialog for file: \"{outFilePath}\".\n", ex);
                    }
                }
                if (!written && writeCnt > 2)
                    return false;
                FileInfo fi = new FileInfo(outFilePath);
                if (fi.Exists && fi.Length > 0)
                {
                    if (fi.Length > 1048576)
                        SetStatusLabelText(this.statusLabelDestination, $"FileSize: {(fi.Length / 1048576)} MB");
                    else if (fi.Length > 2048)
                        SetStatusLabelText(this.statusLabelDestination, $"FileSize: {(fi.Length / 1024)} kb");
                    else SetStatusLabelText(this.statusLabelDestination, $"FileSize: {fi.Length} bytes");
                }

                return true;
            }
            return false;
        }

        /// <summary>
        /// menuMainSave_Click - saves a file
        /// </summary>
        /// <param name="sender">object sender</param>
        /// <param name="e">EventArgs e</param>
        internal void menuMainSave_Click(object sender, EventArgs e)
        {
            // this.pictureBoxRunningPipe.Visible = false;
            if (groupBoxFiles.pictureBoxFileOut.Visible || groupBoxFiles.labelOutputFile.Visible)
            {
                byte[] fileBytes = new byte[0];
                string fileName = "";

                foreach (string filePath in HashFiles)
                {
                    if (!string.IsNullOrEmpty(filePath) && System.IO.File.Exists(filePath))
                    {
                        if (Path.GetFileName(filePath) == groupBoxFiles.labelOutputFile.Text)
                        {
                            fileName = filePath;
                            fileBytes = System.IO.File.ReadAllBytes(filePath);
                            break;
                        }
                    }
                }

                if (SaveBytesDialog(fileBytes, ref fileName))
                {
                    if (HashFiles.Contains(fileName))
                        HashFiles.Remove(fileName);
                    groupBoxFiles.pictureBoxFileOut.Visible = false;
                    groupBoxFiles.labelOutputFile.Visible = false;
                }


            }
        }

        #endregion OpenSave    

        #region change forms

        /// <summary>
        /// Switches to complex WinForm <see cref="EncryptFormMultiControls"/>
        /// </summary>
        /// <param name="sender"></param>
        /// <param name="e"></param>              
        protected internal virtual void menuOptionsModesComplex_Click(object sender, EventArgs e)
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
                Area23Log.LogOriginEx("OneTwoThreeFish.menuOptionsModesComplex_Click", exShow, 1);
                Program.formComplex = new EncryptFormMultiControls();
                Program.formComplex.Show();
            }
            try
            {
                HideAllOtherForms("EncryptFormMultiControls");
            }
            catch (Exception exHide)
            {
                Area23Log.LogOriginEx("OneTwoThreeFish.menuOptionsModesComplex_Click", exHide, 1);
            }
            this.Hide();
            Program.formComplex.Focus();
        }

        /// <summary>
        /// menuOptionsModesSimple_Click - Shows menuMainSimple 
        /// </summary>
        /// <param name="sender"></param>
        /// <param name="e"></param>
        /// <returns><see cref="T:Task"</returns>
        protected internal virtual async Task menuOptionsModesSimple_Click(object sender, EventArgs e)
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
                Area23Log.LogOriginEx("OneTwoThreeFish.menuOptionsModesSimple_Click", exShow, 1);
                Program.formSimple = new EncryptFormSimple();
                await Program.formSimple.ShowAsync();
            }
            try
            {
                HideAllOtherForms("EncryptFormSimple");
            }
            catch (Exception exHide)
            {
                Area23Log.LogOriginEx("OneTwoThreeFish.menuOptionsModesSimple_Click", exHide, 1);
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
                Area23Log.LogOriginEx("EncryptFormMultiControls.menuMainFormAeadCipher_Click", exShow, 1);
                Program.formAead = new EncryptFormAeadCipher();
                Program.formAead.Show();
            }
            try
            {
                HideAllOtherForms("EncryptFormAeadCipher");
            }
            catch (Exception exHide)
            {
                Area23Log.LogOriginEx("EncryptFormMultiControls.menuMainFormAeadCipher_Click", exHide, 1);
            }
            this.Hide();

            Program.formAead.Focus();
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
                Area23Log.LogOriginEx("EncryptFormMultiControls.menuMainItemZenMatrixTest_Click", exShow, 1);
                Program.formZenMatrix = new ZenMatrixForm();
                Program.formZenMatrix.Show();
            }
            try
            {
                HideAllOtherForms("ZenMatrixForm");
            }
            catch (Exception exHide)
            {
                Area23Log.LogOriginEx("EncryptFormMultiControls.menuMainItemZenMatrixTest_Click", exHide, 1);
            }
            this.Hide();

            Program.formZenMatrix.Focus();
        }

        #endregion change forms

        #region Media Methods

        protected internal void SetInfoMessage(string message, ToolTipIcon toolIcon = ToolTipIcon.Info, int duration = 4000)
        {
            SetLabelTextVisible(this.labelInfoMessage, message, true);
            SetStatusLabelText(this.statusLabelMsg, message);
            string toolHeader = toolIcon.ToString();
            switch (toolIcon)
            {
                case ToolTipIcon.Error:
                    toolHeader = "Error";
                    SetLabelBackColor(labelInfoMessage, ColorTranslator.FromHtml("#bab510"));
                    IPlayable.PlaySoundFromResource("sound_error");
                    break;
                case ToolTipIcon.Warning:
                    SetLabelBackColor(labelInfoMessage, Color.LightYellow);
                    toolHeader = "Warning";
                    IPlayable.PlaySoundFromResource("sound_warning");
                    break;
                case ToolTipIcon.Info:
                default:
                    SetLabelBackColor(labelInfoMessage, SystemColors.Info);
                    toolHeader = "Info";
                    IPlayable.PlaySoundFromResource("sound_info");
                    break;
            }

            if (duration > 0)
            {
                System.Timers.Timer setInfoMessageTimer = new System.Timers.Timer { Interval = duration };
                setInfoMessageTimer.Elapsed += (s, en) =>
                {
                    Task.Run(new System.Action(() =>
                    {
                        SetLabelBackColor(labelInfoMessage, SystemColors.Info);
                        SetLabelTextVisible(labelInfoMessage, "", false);
                    }));
                    setInfoMessageTimer.Stop(); // Stop the timer(otherwise keeps on calling)
                };
                setInfoMessageTimer.Start();
            }
        }

        protected internal async Task SetInfoMessageAsync(string message, ToolTipIcon toolIcon = ToolTipIcon.Info, int duration = 4000)
        {
            await labelInfoMessage.SetTextVisibleAsync(message);
            string toolHeader = toolIcon.ToString();
            switch (toolIcon)
            {
                case ToolTipIcon.Error:
                    toolHeader = "Error";
                    await labelInfoMessage.SetBackColorAsync(ColorTranslator.FromHtml("#bab510"));
                    await this.PlaySoundFromResourcesAsync("sound_error");
                    break;
                case ToolTipIcon.Warning:
                    await labelInfoMessage.SetBackColorAsync(Color.LightYellow);
                    toolHeader = "Warning";
                    await this.PlaySoundFromResourcesAsync("sound_warning");
                    break;
                case ToolTipIcon.Info:
                default:
                    await labelInfoMessage.SetBackColorAsync(SystemColors.Info);
                    toolHeader = "Info";
                    if ((++Program.ProgramCount % 23) == 17)
                        await this.PlaySoundFromResourcesAsync("sound_coin");
                    else
                        await this.PlaySoundFromResourcesAsync("sound_info");
                    break;
            }

            if (duration > 0)
            {
                System.Timers.Timer setInfoMessageTimer = new System.Timers.Timer { Interval = duration };
                setInfoMessageTimer.Elapsed += (s, en) =>
                {
                    Task.Run(new System.Action(async () =>
                    {
                        await labelInfoMessage.SetBackColorAsync(SystemColors.Info);
                        await labelInfoMessage.SetTextVisibleAsync("", false);
                    }));
                    setInfoMessageTimer.Stop(); // Stop the timer(otherwise keeps on calling)
                };
                setInfoMessageTimer.Start();
            }

        }

        protected internal void LoadImage_Click(object sender, EventArgs e)
        {
            Util.RandomImage rimg = new Util.RandomImage();                        
            Image picImg = rimg.SaveFileName.GetImageThumbnailFromFile();
            SetPictureBoxImage(groupBoxFiles.pictureBoxFileIn, picImg, rimg.SaveFileName, true);
            SetLabelTextVisible(groupBoxFiles.labelFileIn, Path.GetFileName(rimg.SaveFileName), true);
            HashFiles.Add(rimg.SaveFileName);
        }

        #endregion Media Methods

    }

}
