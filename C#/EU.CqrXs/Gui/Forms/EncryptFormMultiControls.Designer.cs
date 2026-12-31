using System.Windows.Forms;

namespace EU.CqrXs.Gui.Forms
{

    partial class EncryptFormMultiControls
    {
        /// <summary>
        /// Required designer variable.
        /// </summary>
        private System.ComponentModel.IContainer components = null;

        /// <summary>
        /// Clean up any resources being used.
        /// </summary>
        /// <param name="disposing">true if managed resources should be disposed; otherwise, false.</param>
        protected override void Dispose(bool disposing)
        {
            if (disposing && (components != null))
            {
                components.Dispose();
            }
            base.Dispose(disposing);
        }

        #region Windows Form Designer generated code

        /// <summary>
        /// Required method for Designer support - do not modify
        /// the contents of this method with the code editor.
        /// </summary>
        private void InitializeComponent()
        {
            components = new System.ComponentModel.Container();
            System.ComponentModel.ComponentResourceManager resources = new System.ComponentModel.ComponentResourceManager(typeof(EncryptFormMultiControls));
            menuStripEncrypt = new MenuStrip();
            toolMenuMain = new ToolStripMenuItem();
            menuFileOpen = new ToolStripMenuItem();
            menuMainSave = new ToolStripMenuItem();
            menuMainSeperator0 = new ToolStripSeparator();
            menuMainSetPipe = new ToolStripMenuItem();
            menuMainHashKey = new ToolStripMenuItem();
            menuMainHashPipe = new ToolStripMenuItem();
            menuMainSeperator1 = new ToolStripSeparator();
            menuMainEncrypt = new ToolStripMenuItem();
            menuMainDecrypt = new ToolStripMenuItem();
            menuMainDownloadImage = new ToolStripMenuItem();
            menuMainRandomText = new ToolStripMenuItem();
            menuMainReset = new ToolStripMenuItem();
            menuMainSeperator2 = new ToolStripSeparator();
            menuFileExit = new ToolStripMenuItem();
            cipherModeToolStripMenuItem = new ToolStripMenuItem();
            menuCipherModeItemCBC = new ToolStripMenuItem();
            menuCipherModeItemCCM = new ToolStripMenuItem();
            menuCipherModeItemCFB = new ToolStripMenuItem();
            menuCipherModeItemCTS = new ToolStripMenuItem();
            menuCipherModeItemEAX = new ToolStripMenuItem();
            menuCipherModeItemECB = new ToolStripMenuItem();
            menuCipherModeItemGOFB = new ToolStripMenuItem();
            menuCompression = new ToolStripMenuItem();
            zmenu7z = new ToolStripMenuItem();
            zmenuBZip2 = new ToolStripMenuItem();
            zmenuGZip = new ToolStripMenuItem();
            zmenuZip = new ToolStripMenuItem();
            zmenuNone = new ToolStripMenuItem();
            menuEncoding = new ToolStripMenuItem();
            menuEncNone = new ToolStripMenuItem();
            menuEncBase16 = new ToolStripMenuItem();
            menuEncHex16 = new ToolStripMenuItem();
            menuEncBase32 = new ToolStripMenuItem();
            menuEncHex32 = new ToolStripMenuItem();
            menuEncHex64 = new ToolStripMenuItem();
            menuEncBase64 = new ToolStripMenuItem();
            menuEncUu = new ToolStripMenuItem();
            menuEncXx = new ToolStripMenuItem();
            menuEncAscii85 = new ToolStripMenuItem();
            menuOptionsMenuModes = new ToolStripMenuItem();
            menuMainFormComplex = new ToolStripMenuItem();
            menuMainFormSimple = new ToolStripMenuItem();
            menuMainFormAeadCipher = new ToolStripMenuItem();
            menuMainFormOneTwoThreeFish = new ToolStripMenuItem();
            menuMainFormZenMatrix = new ToolStripMenuItem();
            menuHash = new ToolStripMenuItem();
            menuHashEmpty = new ToolStripMenuItem();
            menuHashSeparator0 = new ToolStripSeparator();
            menuHashBCrypt = new ToolStripMenuItem();
            menuHashBlake2xs = new ToolStripMenuItem();
            menuHashCShake = new ToolStripMenuItem();
            menuHashDstu7564 = new ToolStripMenuItem();
            menuHashSeparator1 = new ToolStripSeparator();
            menuHashHex = new ToolStripMenuItem();
            menuHashMD5 = new ToolStripMenuItem();
            menuHashOct = new ToolStripMenuItem();
            menuHashSeparator2 = new ToolStripSeparator();
            menuHashOpenBSDCrypt = new ToolStripMenuItem();
            menuHashRipeMD256 = new ToolStripMenuItem();
            menuHashSeparator3 = new ToolStripSeparator();
            menuHashSha1 = new ToolStripMenuItem();
            menuHashSha256 = new ToolStripMenuItem();
            menuHashSha384 = new ToolStripMenuItem();
            menuHashSha512 = new ToolStripMenuItem();
            menuHashSeparator4 = new ToolStripSeparator();
            menuHashSCrypt = new ToolStripMenuItem();
            menuHashTupleHash = new ToolStripMenuItem();
            menuHashWhirlpool = new ToolStripMenuItem();
            optionsToolStripMenuItem = new ToolStripMenuItem();
            menuOptionsItemsWarnings = new ToolStripMenuItem();
            warnOnEmptyPipeToolStripMenuItem = new ToolStripMenuItem();
            warnOnDoubleZippingToolStripMenuItem = new ToolStripMenuItem();
            verifyEncryptionToolStripMenuItem = new ToolStripMenuItem();
            sha512ToolStripMenuItem = new ToolStripMenuItem();
            bytesOfFileToolStripMenuItem = new ToolStripMenuItem();
            menuOptionsMenuSettings = new ToolStripMenuItem();
            menuItemCreatePipeSettingsFromFileName = new ToolStripMenuItem();
            menuFileSettingsItemAutomaticallySaveToTemp = new ToolStripMenuItem();
            menuFileSettingsItemSaveSettingsToJson = new ToolStripMenuItem();
            menuOptionsMenuVisualModes = new ToolStripMenuItem();
            menuVisualModesItemClassic = new ToolStripMenuItem();
            menuVisualModesItemDark = new ToolStripMenuItem();
            menuVisualModesItemSystem = new ToolStripMenuItem();
            menuSerialize = new ToolStripMenuItem();
            menuJson = new ToolStripMenuItem();
            menuXml = new ToolStripMenuItem();
            menuRaw = new ToolStripMenuItem();
            toolStripMenuItem1 = new ToolStripMenuItem();
            menuHelp = new ToolStripMenuItem();
            menuAbout = new ToolStripMenuItem();
            menuHelpHelp = new ToolStripMenuItem();
            menuMainAsymmetric = new ToolStripMenuItem();
            menuHelpUrlFetch = new ToolStripMenuItem();
            menuOptionsMenuWindowsCharHexDecOctBin = new ToolStripMenuItem();
            menuOptionsMenuWindowsitemAbout = new ToolStripMenuItem();
            comboBoxAlgo = new ComboBox();
            enumOptionsBindingSource = new BindingSource(components);
            textBoxKey = new TextBox();
            pictureBoxKey = new PictureBox();
            pictureBoxHash = new PictureBox();
            textBoxHash = new TextBox();
            buttonSetPipeline = new Button();
            buttonReset = new Button();
            pictureBoxAddAlgo = new PictureBox();
            textBoxPipe = new TextBox();
            buttonEncrypt = new Button();
            buttonDecrypt = new Button();
            pictureBoxDelete = new PictureBox();
            comboBoxCompression = new ComboBox();
            comboBoxEncoding = new ComboBox();
            buttonRandomText = new Button();
            buttonHashPipe = new Button();
            radioButtonListHash = new EU.CqrXs.Gui.Controls.RadioButtonList();
            labelInfoMessage = new Label();
            statusStrip = new StatusStrip();
            statusLabelSource = new ToolStripStatusLabel();
            statusLabelMsg = new ToolStripStatusLabel();
            statusLabelDestination = new ToolStripStatusLabel();
            progressBar = new ProgressBar();
            groupBoxFiles = new EU.CqrXs.Gui.Controls.GroupBoxFiles();
            panelPipe = new Panel();
            panelButtonsMessage = new Panel();
            tabControlWithHexSrc = new TextBox();
            tabControlWithHexDest = new TextBox();
            comboBoxCipherModes = new ComboBox();
            menuItemIncludeStreamCiphers = new ToolStripMenuItem();
            menuItemIncludeBlockCiphers =  new ToolStripMenuItem();
            menuItemIncludeAeadCiphers =  new ToolStripMenuItem();
            menuItemIncludeWrapCiphers =  new ToolStripMenuItem();
            menuStripEncrypt.SuspendLayout();
            ((System.ComponentModel.ISupportInitialize)enumOptionsBindingSource).BeginInit();
            ((System.ComponentModel.ISupportInitialize)pictureBoxKey).BeginInit();
            ((System.ComponentModel.ISupportInitialize)pictureBoxHash).BeginInit();
            ((System.ComponentModel.ISupportInitialize)pictureBoxAddAlgo).BeginInit();
            ((System.ComponentModel.ISupportInitialize)pictureBoxDelete).BeginInit();
            statusStrip.SuspendLayout();
            panelPipe.SuspendLayout();
            panelButtonsMessage.SuspendLayout();
            SuspendLayout();
            // 
            // menuStripEncrypt
            // 
            menuStripEncrypt.AllowMerge = false;
            menuStripEncrypt.BackColor = SystemColors.MenuBar;
            menuStripEncrypt.Font = new Font("Lucida Sans Typewriter", 9F);
            menuStripEncrypt.Items.AddRange(new ToolStripItem[] { toolMenuMain, cipherModeToolStripMenuItem, menuCompression, menuEncoding, menuOptionsMenuModes, menuHash, optionsToolStripMenuItem, menuSerialize, menuHelp });
            menuStripEncrypt.Location = new Point(0, 0);
            menuStripEncrypt.Name = "menuStripEncrypt";
            menuStripEncrypt.Padding = new Padding(3, 2, 2, 2);
            menuStripEncrypt.Size = new Size(1008, 24);
            menuStripEncrypt.TabIndex = 0;
            menuStripEncrypt.Text = "menuStripEncrypt";
            // 
            // toolMenuMain
            // 
            toolMenuMain.DropDownItems.AddRange(new ToolStripItem[] { menuFileOpen, menuMainSave, menuMainSeperator0, menuMainSetPipe, menuMainHashKey, menuMainHashPipe, menuMainSeperator1, menuMainEncrypt, menuMainDecrypt, menuMainDownloadImage, menuMainRandomText, menuMainReset, menuMainSeperator2, menuFileExit });
            toolMenuMain.Font = new Font("Lucida Sans Typewriter", 10F);
            toolMenuMain.Name = "toolMenuMain";
            toolMenuMain.Size = new Size(51, 20);
            toolMenuMain.Text = "Main";
            // 
            // menuFileOpen
            // 
            menuFileOpen.BackColor = SystemColors.Menu;
            menuFileOpen.Name = "menuFileOpen";
            menuFileOpen.ShortcutKeys = Keys.Control | Keys.O;
            menuFileOpen.Size = new Size(180, 22);
            menuFileOpen.Text = "Open";
            menuFileOpen.Click += menuFileOpen_Click;
            // 
            // menuMainSave
            // 
            menuMainSave.BackColor = SystemColors.Menu;
            menuMainSave.Name = "menuMainSave";
            menuMainSave.ShortcutKeys = Keys.Control | Keys.S;
            menuMainSave.Size = new Size(180, 22);
            menuMainSave.Text = "Save";
            menuMainSave.Click += menuMainSave_Click;
            // 
            // menuMainSeperator0
            // 
            menuMainSeperator0.BackColor = SystemColors.GradientInactiveCaption;
            menuMainSeperator0.Name = "menuMainSeperator0";
            menuMainSeperator0.Size = new Size(177, 6);
            // 
            // menuMainSetPipe
            // 
            menuMainSetPipe.BackColor = SystemColors.Menu;
            menuMainSetPipe.Name = "menuMainSetPipe";
            menuMainSetPipe.Size = new Size(180, 22);
            menuMainSetPipe.Text = "Set Pipe";
            menuMainSetPipe.Click += SetPipeline_Click;
            // 
            // menuMainHashKey
            // 
            menuMainHashKey.BackColor = SystemColors.Menu;
            menuMainHashKey.Name = "menuMainHashKey";
            menuMainHashKey.Size = new Size(180, 22);
            menuMainHashKey.Text = "Hash Key";
            menuMainHashKey.Click += Hash_Click;
            // 
            // menuMainHashPipe
            // 
            menuMainHashPipe.BackColor = SystemColors.Menu;
            menuMainHashPipe.Name = "menuMainHashPipe";
            menuMainHashPipe.Size = new Size(180, 22);
            menuMainHashPipe.Text = "Hash Pipe";
            menuMainHashPipe.Click += Hash_Pipe_Click;
            // 
            // menuMainSeperator1
            // 
            menuMainSeperator1.BackColor = SystemColors.GradientInactiveCaption;
            menuMainSeperator1.Name = "menuMainSeperator1";
            menuMainSeperator1.Size = new Size(177, 6);
            // 
            // menuMainEncrypt
            // 
            menuMainEncrypt.BackColor = SystemColors.Menu;
            menuMainEncrypt.Name = "menuMainEncrypt";
            menuMainEncrypt.Size = new Size(180, 22);
            menuMainEncrypt.Text = "Encrypt";
            // 
            // menuMainDecrypt
            // 
            menuMainDecrypt.BackColor = SystemColors.Menu;
            menuMainDecrypt.Name = "menuMainDecrypt";
            menuMainDecrypt.Size = new Size(180, 22);
            menuMainDecrypt.Text = "Decrypt";
            // 
            // menuMainDownloadImage
            // 
            menuMainDownloadImage.BackColor = SystemColors.Menu;
            menuMainDownloadImage.Name = "menuMainDownloadImage";
            menuMainDownloadImage.Size = new Size(180, 22);
            menuMainDownloadImage.Text = "Ramdom Image";
            menuMainDownloadImage.Click += LoadImage_Click;
            // 
            // menuMainRandomText
            // 
            menuMainRandomText.BackColor = SystemColors.Menu;
            menuMainRandomText.Name = "menuMainRandomText";
            menuMainRandomText.Size = new Size(180, 22);
            menuMainRandomText.Text = "Random Text";
            menuMainRandomText.Click += RandomText_Click;
            // 
            // menuMainReset
            // 
            menuMainReset.BackColor = SystemColors.Menu;
            menuMainReset.Name = "menuMainReset";
            menuMainReset.Size = new Size(180, 22);
            menuMainReset.Text = "Reset";
            // 
            // menuMainSeperator2
            // 
            menuMainSeperator2.BackColor = SystemColors.GradientInactiveCaption;
            menuMainSeperator2.Name = "menuMainSeperator2";
            menuMainSeperator2.Size = new Size(177, 6);
            // 
            // menuFileExit
            // 
            menuFileExit.BackColor = SystemColors.Menu;
            menuFileExit.Name = "menuFileExit";
            menuFileExit.ShortcutKeys = Keys.Alt | Keys.F4;
            menuFileExit.Size = new Size(180, 22);
            menuFileExit.Text = "Exit";
            menuFileExit.Click += menuFileExit_Click;
            // 
            // cipherModeToolStripMenuItem
            // 
            cipherModeToolStripMenuItem.DropDownItems.AddRange(new ToolStripItem[] { menuCipherModeItemCBC, menuCipherModeItemCCM, menuCipherModeItemCFB, menuCipherModeItemCTS, menuCipherModeItemEAX, menuCipherModeItemECB, menuCipherModeItemGOFB });
            cipherModeToolStripMenuItem.Font = new Font("Lucida Sans Typewriter", 10F);
            cipherModeToolStripMenuItem.Name = "cipherModeToolStripMenuItem";
            cipherModeToolStripMenuItem.Size = new Size(99, 20);
            cipherModeToolStripMenuItem.Text = "CipherMode";
            // 
            // menuCipherModeItemCBC
            // 
            menuCipherModeItemCBC.BackColor = SystemColors.Menu;
            menuCipherModeItemCBC.Name = "menuCipherModeItemCBC";
            menuCipherModeItemCBC.Size = new Size(180, 22);
            menuCipherModeItemCBC.Text = "CBC";
            // 
            // menuCipherModeItemCCM
            // 
            menuCipherModeItemCCM.BackColor = SystemColors.GradientInactiveCaption;
            menuCipherModeItemCCM.Enabled = false;
            menuCipherModeItemCCM.Name = "menuCipherModeItemCCM";
            menuCipherModeItemCCM.Size = new Size(180, 22);
            menuCipherModeItemCCM.Text = "CCM";
            // 
            // menuCipherModeItemCFB
            // 
            menuCipherModeItemCFB.BackColor = SystemColors.Menu;
            menuCipherModeItemCFB.Name = "menuCipherModeItemCFB";
            menuCipherModeItemCFB.Size = new Size(180, 22);
            menuCipherModeItemCFB.Text = "CFB";
            // 
            // menuCipherModeItemCTS
            // 
            menuCipherModeItemCTS.BackColor = SystemColors.Menu;
            menuCipherModeItemCTS.Name = "menuCipherModeItemCTS";
            menuCipherModeItemCTS.Size = new Size(180, 22);
            menuCipherModeItemCTS.Text = "CTS";
            // 
            // menuCipherModeItemEAX
            // 
            menuCipherModeItemEAX.BackColor = SystemColors.GradientInactiveCaption;
            menuCipherModeItemEAX.Enabled = false;
            menuCipherModeItemEAX.Name = "menuCipherModeItemEAX";
            menuCipherModeItemEAX.Size = new Size(180, 22);
            menuCipherModeItemEAX.Text = "EAX";
            // 
            // menuCipherModeItemECB
            // 
            menuCipherModeItemECB.BackColor = SystemColors.Menu;
            menuCipherModeItemECB.Checked = true;
            menuCipherModeItemECB.CheckState = CheckState.Checked;
            menuCipherModeItemECB.Name = "menuCipherModeItemECB";
            menuCipherModeItemECB.Size = new Size(180, 22);
            menuCipherModeItemECB.Text = "ECB";
            // 
            // menuCipherModeItemGOFB
            // 
            menuCipherModeItemGOFB.BackColor = SystemColors.Menu;
            menuCipherModeItemGOFB.Name = "menuCipherModeItemGOFB";
            menuCipherModeItemGOFB.Size = new Size(180, 22);
            menuCipherModeItemGOFB.Text = "GOFB";
            // 
            // menuCompression
            // 
            menuCompression.DropDownItems.AddRange(new ToolStripItem[] { zmenu7z, zmenuBZip2, zmenuGZip, zmenuZip, zmenuNone });
            menuCompression.Font = new Font("Lucida Sans Typewriter", 10F);
            menuCompression.Name = "menuCompression";
            menuCompression.Size = new Size(107, 20);
            menuCompression.Text = "Compression";
            // 
            // zmenu7z
            // 
            zmenu7z.BackColor = SystemColors.GradientInactiveCaption;
            zmenu7z.Enabled = false;
            zmenu7z.Name = "zmenu7z";
            zmenu7z.ShortcutKeys = Keys.Control | Keys.D7;
            zmenu7z.Size = new Size(180, 22);
            zmenu7z.Text = "7z";
            // 
            // zmenuBZip2
            // 
            zmenuBZip2.BackColor = SystemColors.Menu;
            zmenuBZip2.Enabled = false;
            zmenuBZip2.Name = "zmenuBZip2";
            zmenuBZip2.ShortcutKeys = Keys.Control | Keys.B;
            zmenuBZip2.Size = new Size(180, 22);
            zmenuBZip2.Text = "BZip2";
            // 
            // zmenuGZip
            // 
            zmenuGZip.BackColor = SystemColors.Menu;
            zmenuGZip.Name = "zmenuGZip";
            zmenuGZip.ShortcutKeys = Keys.Control | Keys.G;
            zmenuGZip.Size = new Size(180, 22);
            zmenuGZip.Text = "GZip";
            // 
            // zmenuZip
            // 
            zmenuZip.BackColor = SystemColors.Menu;
            zmenuZip.Name = "zmenuZip";
            zmenuZip.ShortcutKeys = Keys.Control | Keys.Z;
            zmenuZip.Size = new Size(180, 22);
            zmenuZip.Text = "Zip";
            // 
            // zmenuNone
            // 
            zmenuNone.BackColor = SystemColors.Menu;
            zmenuNone.Checked = true;
            zmenuNone.CheckState = CheckState.Checked;
            zmenuNone.Name = "zmenuNone";
            zmenuNone.ShortcutKeys = Keys.Control | Keys.N;
            zmenuNone.Size = new Size(180, 22);
            zmenuNone.Text = "None";
            // 
            // menuEncoding
            // 
            menuEncoding.DropDownItems.AddRange(new ToolStripItem[] { menuEncNone, menuEncBase16, menuEncHex16, menuEncBase32, menuEncHex32, menuEncHex64, menuEncBase64, menuEncUu, menuEncXx, menuEncAscii85 });
            menuEncoding.Font = new Font("Lucida Sans Typewriter", 10F);
            menuEncoding.Name = "menuEncoding";
            menuEncoding.ShortcutKeys = Keys.Alt | Keys.E;
            menuEncoding.Size = new Size(83, 20);
            menuEncoding.Text = "Encoding";
            // 
            // menuEncNone
            // 
            menuEncNone.BackColor = SystemColors.Menu;
            menuEncNone.Name = "menuEncNone";
            menuEncNone.Size = new Size(180, 22);
            menuEncNone.Text = "None";
            menuEncNone.ToolTipText = "no encoding, let it be binary as it is";
            // 
            // menuEncBase16
            // 
            menuEncBase16.BackColor = SystemColors.Menu;
            menuEncBase16.Name = "menuEncBase16";
            menuEncBase16.Size = new Size(180, 22);
            menuEncBase16.Text = "Base16";
            menuEncBase16.ToolTipText = "base16 en-/decoding";
            // 
            // menuEncHex16
            // 
            menuEncHex16.BackColor = SystemColors.Menu;
            menuEncHex16.Name = "menuEncHex16";
            menuEncHex16.Size = new Size(180, 22);
            menuEncHex16.Text = "Hex16";
            menuEncHex16.ToolTipText = "hexadecimal half byte encoding";
            // 
            // menuEncBase32
            // 
            menuEncBase32.BackColor = SystemColors.Menu;
            menuEncBase32.Name = "menuEncBase32";
            menuEncBase32.Size = new Size(180, 22);
            menuEncBase32.Text = "Base32";
            menuEncBase32.ToolTipText = "base32 en-/decoding";
            // 
            // menuEncHex32
            // 
            menuEncHex32.BackColor = SystemColors.Menu;
            menuEncHex32.Name = "menuEncHex32";
            menuEncHex32.Size = new Size(180, 22);
            menuEncHex32.Text = "Hex32";
            // 
            // menuEncHex64
            // 
            menuEncHex64.BackColor = SystemColors.Menu;
            menuEncHex64.Name = "menuEncHex64";
            menuEncHex64.Size = new Size(180, 22);
            menuEncHex64.Text = "Hex64";
            menuEncHex64.ToolTipText = "base64 mime en-/decoding";
            // 
            // menuEncBase64
            // 
            menuEncBase64.BackColor = SystemColors.Menu;
            menuEncBase64.Checked = true;
            menuEncBase64.CheckState = CheckState.Checked;
            menuEncBase64.Name = "menuEncBase64";
            menuEncBase64.Size = new Size(180, 22);
            menuEncBase64.Text = "Base64";
            menuEncBase64.ToolTipText = "base64 mime en-/decoding";
            // 
            // menuEncUu
            // 
            menuEncUu.BackColor = SystemColors.Menu;
            menuEncUu.Name = "menuEncUu";
            menuEncUu.Size = new Size(180, 22);
            menuEncUu.Text = "Uu";
            menuEncUu.ToolTipText = "unix 2 unix en-/decoding, see uuencode, uudecode";
            // 
            // menuEncXx
            // 
            menuEncXx.BackColor = SystemColors.Menu;
            menuEncXx.Name = "menuEncXx";
            menuEncXx.Size = new Size(180, 22);
            menuEncXx.Text = "Xx";
            // 
            // menuEncAscii85
            // 
            menuEncAscii85.BackColor = SystemColors.Menu;
            menuEncAscii85.Name = "menuEncAscii85";
            menuEncAscii85.Size = new Size(180, 22);
            menuEncAscii85.Text = "Ascii85";
            menuEncAscii85.ToolTipText = "Ascii85 en-/decoding, see base85 encoding or pdf btoa.";
            // 
            // menuOptionsMenuModes
            // 
            menuOptionsMenuModes.BackColor = SystemColors.MenuBar;
            menuOptionsMenuModes.DropDownItems.AddRange(new ToolStripItem[] { menuMainFormComplex, menuMainFormSimple, menuMainFormAeadCipher, menuMainFormOneTwoThreeFish, menuMainFormZenMatrix });
            menuOptionsMenuModes.Font = new Font("Lucida Sans Typewriter", 10F);
            menuOptionsMenuModes.ForeColor = SystemColors.MenuText;
            menuOptionsMenuModes.Name = "menuOptionsMenuModes";
            menuOptionsMenuModes.Size = new Size(59, 20);
            menuOptionsMenuModes.Text = "Forms";
            // 
            // menuMainFormComplex
            // 
            menuMainFormComplex.BackColor = SystemColors.Menu;
            menuMainFormComplex.Checked = true;
            menuMainFormComplex.CheckState = CheckState.Checked;
            menuMainFormComplex.ForeColor = SystemColors.MenuText;
            menuMainFormComplex.Enabled = false;
            menuMainFormComplex.Name = "menuMainFormComplex";
            menuMainFormComplex.Size = new Size(180, 22);
            menuMainFormComplex.Text = "Complex mode";
            // 
            // menuMainFormSimple
            // 
            menuMainFormSimple.BackColor = SystemColors.Menu;
            menuMainFormSimple.ForeColor = SystemColors.MenuText;
            menuMainFormSimple.Name = "menuMainFormSimple";
            menuMainFormSimple.Size = new Size(180, 22);
            menuMainFormSimple.Text = "Simple mode";
            // 
            // menuMainFormAeadCipher
            // 
            menuMainFormAeadCipher.BackColor = SystemColors.Menu;
            menuMainFormAeadCipher.ForeColor = SystemColors.MenuText;
            menuMainFormAeadCipher.Name = "menuMainFormAeadCipher";
            menuMainFormAeadCipher.Size = new Size(180, 22);
            menuMainFormAeadCipher.Text = "Aead Cipher mode";
            // 
            // menuMainFormOneTwoThreeFish
            // 
            menuMainFormOneTwoThreeFish.BackColor = SystemColors.Menu;
            menuMainFormOneTwoThreeFish.ForeColor = SystemColors.MenuText;
            menuMainFormOneTwoThreeFish.Name = "menuMainFormOneTwoThreeFish";
            menuMainFormOneTwoThreeFish.Size = new Size(180, 22);
            menuMainFormOneTwoThreeFish.Text = "123-Fish";
            // 
            // menuMainFormZenMatrix
            // 
            menuMainFormZenMatrix.BackColor = SystemColors.Menu;
            menuMainFormZenMatrix.ForeColor = SystemColors.MenuText;
            menuMainFormZenMatrix.Name = "menuMainFormZenMatrix";
            menuMainFormZenMatrix.Size = new Size(180, 22);
            menuMainFormZenMatrix.Text = "ZenMatrixTest";
            // 
            // menuHash
            // 
            menuHash.DropDownItems.AddRange(new ToolStripItem[] { menuHashEmpty, menuHashSeparator0, menuHashBCrypt, menuHashBlake2xs, menuHashCShake, menuHashDstu7564, menuHashSeparator1, menuHashHex, menuHashMD5, menuHashOct, menuHashSeparator2, menuHashOpenBSDCrypt, menuHashRipeMD256, menuHashSeparator3, menuHashSha1, menuHashSha256, menuHashSha384, menuHashSha512, menuHashSeparator4, menuHashSCrypt, menuHashTupleHash, menuHashWhirlpool });
            menuHash.Font = new Font("Lucida Sans Typewriter", 10F);
            menuHash.Name = "menuHash";
            menuHash.Size = new Size(51, 20);
            menuHash.Text = "Hash";
            // 
            // menuHashEmpty
            // 
            menuHashEmpty.BackColor = SystemColors.Menu;
            menuHashEmpty.Checked = true;
            menuHashEmpty.CheckState = CheckState.Checked;
            menuHashEmpty.Name = "menuHashEmpty";
            menuHashEmpty.Size = new Size(180, 22);
            menuHashEmpty.Tag = "";
            menuHashEmpty.Text = "Empty";
            // 
            // menuHashSeparator0
            // 
            menuHashSeparator0.BackColor = SystemColors.GradientInactiveCaption;
            menuHashSeparator0.Name = "menuHashSeparator0";
            menuHashSeparator0.Size = new Size(177, 6);
            // 
            // menuHashBCrypt
            // 
            menuHashBCrypt.BackColor = SystemColors.MenuBar;
            menuHashBCrypt.Name = "menuHashBCrypt";
            menuHashBCrypt.Size = new Size(180, 22);
            menuHashBCrypt.Text = "B-Crypt";
            // 
            // menuHashBlake2xs
            // 
            menuHashBlake2xs.BackColor = SystemColors.MenuBar;
            menuHashBlake2xs.Name = "menuHashBlake2xs";
            menuHashBlake2xs.Size = new Size(180, 22);
            menuHashBlake2xs.Text = "Blake2xs";
            // 
            // menuHashCShake
            // 
            menuHashCShake.BackColor = SystemColors.MenuBar;
            menuHashCShake.Name = "menuHashCShake";
            menuHashCShake.Size = new Size(180, 22);
            menuHashCShake.Text = "CShake";
            // 
            // menuHashDstu7564
            // 
            menuHashDstu7564.BackColor = SystemColors.MenuBar;
            menuHashDstu7564.Name = "menuHashDstu7564";
            menuHashDstu7564.Size = new Size(180, 22);
            menuHashDstu7564.Text = "Dstu7564";
            // 
            // menuHashSeparator1
            // 
            menuHashSeparator1.BackColor = SystemColors.GradientInactiveCaption;
            menuHashSeparator1.Name = "menuHashSeparator1";
            menuHashSeparator1.Size = new Size(177, 6);
            // 
            // menuHashHex
            // 
            menuHashHex.BackColor = SystemColors.Menu;
            menuHashHex.Name = "menuHashHex";
            menuHashHex.Size = new Size(180, 22);
            menuHashHex.Text = "Hex";
            // 
            // menuHashMD5
            // 
            menuHashMD5.BackColor = SystemColors.Menu;
            menuHashMD5.Name = "menuHashMD5";
            menuHashMD5.Size = new Size(180, 22);
            menuHashMD5.Tag = "";
            menuHashMD5.Text = "MD5";
            // 
            // menuHashOct
            // 
            menuHashOct.BackColor = SystemColors.Menu;
            menuHashOct.Name = "menuHashOct";
            menuHashOct.Size = new Size(180, 22);
            menuHashOct.Tag = "";
            menuHashOct.Text = "Oct";
            // 
            // menuHashSeparator2
            // 
            menuHashSeparator2.BackColor = SystemColors.GradientInactiveCaption;
            menuHashSeparator2.Name = "menuHashSeparator2";
            menuHashSeparator2.Size = new Size(177, 6);
            // 
            // menuHashOpenBSDCrypt
            // 
            menuHashOpenBSDCrypt.BackColor = SystemColors.MenuBar;
            menuHashOpenBSDCrypt.Name = "menuHashOpenBSDCrypt";
            menuHashOpenBSDCrypt.Size = new Size(180, 22);
            menuHashOpenBSDCrypt.Text = "OpenBSDCrypt";
            // 
            // menuHashRipeMD256
            // 
            menuHashRipeMD256.BackColor = SystemColors.MenuBar;
            menuHashRipeMD256.Name = "menuHashRipeMD256";
            menuHashRipeMD256.Size = new Size(180, 22);
            menuHashRipeMD256.Text = "RipeMD256";
            // 
            // menuHashSeparator3
            // 
            menuHashSeparator3.BackColor = SystemColors.GradientInactiveCaption;
            menuHashSeparator3.Name = "menuHashSeparator3";
            menuHashSeparator3.Size = new Size(177, 6);
            // 
            // menuHashSha1
            // 
            menuHashSha1.BackColor = SystemColors.Menu;
            menuHashSha1.MergeAction = MergeAction.Insert;
            menuHashSha1.Name = "menuHashSha1";
            menuHashSha1.Size = new Size(180, 22);
            menuHashSha1.Text = "Sha1";
            // 
            // menuHashSha256
            // 
            menuHashSha256.BackColor = SystemColors.Menu;
            menuHashSha256.Name = "menuHashSha256";
            menuHashSha256.Size = new Size(180, 22);
            menuHashSha256.Text = "Sha256";
            // 
            // menuHashSha384
            // 
            menuHashSha384.BackColor = SystemColors.Menu;
            menuHashSha384.Name = "menuHashSha384";
            menuHashSha384.Size = new Size(180, 22);
            menuHashSha384.Text = "Sha384";
            // 
            // menuHashSha512
            // 
            menuHashSha512.BackColor = SystemColors.Menu;
            menuHashSha512.Name = "menuHashSha512";
            menuHashSha512.Size = new Size(180, 22);
            menuHashSha512.Text = "Sha512";
            // 
            // menuHashSeparator4
            // 
            menuHashSeparator4.BackColor = SystemColors.GradientInactiveCaption;
            menuHashSeparator4.Name = "menuHashSeparator4";
            menuHashSeparator4.Size = new Size(177, 6);
            // 
            // menuHashSCrypt
            // 
            menuHashSCrypt.BackColor = SystemColors.MenuBar;
            menuHashSCrypt.Name = "menuHashSCrypt";
            menuHashSCrypt.Size = new Size(180, 22);
            menuHashSCrypt.Text = "S-Crypt";
            // 
            // menuHashTupleHash
            // 
            menuHashTupleHash.BackColor = SystemColors.MenuBar;
            menuHashTupleHash.Name = "menuHashTupleHash";
            menuHashTupleHash.Size = new Size(180, 22);
            menuHashTupleHash.Text = "TupleHash";
            // 
            // menuHashWhirlpool
            // 
            menuHashWhirlpool.BackColor = SystemColors.MenuBar;
            menuHashWhirlpool.Name = "menuHashWhirlpool";
            menuHashWhirlpool.Size = new Size(180, 22);
            menuHashWhirlpool.Text = "Whirlpool";
            // 
            // optionsToolStripMenuItem
            // 
            optionsToolStripMenuItem.DropDownItems.AddRange(new ToolStripItem[] { menuOptionsItemsWarnings, verifyEncryptionToolStripMenuItem, menuOptionsMenuSettings, menuOptionsMenuVisualModes });
            optionsToolStripMenuItem.Font = new Font("Lucida Sans Typewriter", 10F);
            optionsToolStripMenuItem.ForeColor = SystemColors.MenuText;
            optionsToolStripMenuItem.Name = "optionsToolStripMenuItem";
            optionsToolStripMenuItem.Size = new Size(75, 20);
            optionsToolStripMenuItem.Text = "Options";
            // 
            // menuOptionsItemsWarnings
            // 
            menuOptionsItemsWarnings.BackColor = SystemColors.MenuBar;
            menuOptionsItemsWarnings.DropDownItems.AddRange(new ToolStripItem[] { warnOnEmptyPipeToolStripMenuItem, warnOnDoubleZippingToolStripMenuItem });
            menuOptionsItemsWarnings.Name = "menuOptionsItemsWarnings";
            menuOptionsItemsWarnings.Size = new Size(210, 22);
            menuOptionsItemsWarnings.Text = "Warnings";
            // 
            // warnOnEmptyPipeToolStripMenuItem
            // 
            warnOnEmptyPipeToolStripMenuItem.BackColor = SystemColors.Menu;
            warnOnEmptyPipeToolStripMenuItem.CheckOnClick = true;
            warnOnEmptyPipeToolStripMenuItem.ForeColor = SystemColors.MenuText;
            warnOnEmptyPipeToolStripMenuItem.Name = "warnOnEmptyPipeToolStripMenuItem";
            warnOnEmptyPipeToolStripMenuItem.Size = new Size(250, 22);
            warnOnEmptyPipeToolStripMenuItem.Text = "Warn on empty pipe";
            warnOnEmptyPipeToolStripMenuItem.ToolTipText = "Warn on en-/decrypting when cipher pipe is empty";
            // 
            // warnOnDoubleZippingToolStripMenuItem
            // 
            warnOnDoubleZippingToolStripMenuItem.BackColor = SystemColors.Menu;
            warnOnDoubleZippingToolStripMenuItem.Checked = true;
            warnOnDoubleZippingToolStripMenuItem.CheckOnClick = true;
            warnOnDoubleZippingToolStripMenuItem.CheckState = CheckState.Checked;
            warnOnDoubleZippingToolStripMenuItem.ForeColor = SystemColors.MenuText;
            warnOnDoubleZippingToolStripMenuItem.Name = "warnOnDoubleZippingToolStripMenuItem";
            warnOnDoubleZippingToolStripMenuItem.Size = new Size(250, 22);
            warnOnDoubleZippingToolStripMenuItem.Text = "Warn on double zipping";
            warnOnDoubleZippingToolStripMenuItem.ToolTipText = "Warns user, if he compresses again an already compressed file.";
            // 
            // verifyEncryptionToolStripMenuItem
            // 
            verifyEncryptionToolStripMenuItem.BackColor = SystemColors.MenuBar;
            verifyEncryptionToolStripMenuItem.DropDownItems.AddRange(new ToolStripItem[] { sha512ToolStripMenuItem, bytesOfFileToolStripMenuItem });
            verifyEncryptionToolStripMenuItem.ForeColor = SystemColors.MenuText;
            verifyEncryptionToolStripMenuItem.Name = "verifyEncryptionToolStripMenuItem";
            verifyEncryptionToolStripMenuItem.Size = new Size(210, 22);
            verifyEncryptionToolStripMenuItem.Text = "Verify Encryption";
            // 
            // sha512ToolStripMenuItem
            // 
            sha512ToolStripMenuItem.BackColor = SystemColors.Menu;
            sha512ToolStripMenuItem.Checked = true;
            sha512ToolStripMenuItem.CheckOnClick = true;
            sha512ToolStripMenuItem.CheckState = CheckState.Checked;
            sha512ToolStripMenuItem.ForeColor = SystemColors.MenuText;
            sha512ToolStripMenuItem.Name = "sha512ToolStripMenuItem";
            sha512ToolStripMenuItem.Size = new Size(210, 22);
            sha512ToolStripMenuItem.Text = "sha512 hash";
            // 
            // bytesOfFileToolStripMenuItem
            // 
            bytesOfFileToolStripMenuItem.BackColor = SystemColors.Menu;
            bytesOfFileToolStripMenuItem.CheckOnClick = true;
            bytesOfFileToolStripMenuItem.ForeColor = SystemColors.MenuText;
            bytesOfFileToolStripMenuItem.Name = "bytesOfFileToolStripMenuItem";
            bytesOfFileToolStripMenuItem.Size = new Size(210, 22);
            bytesOfFileToolStripMenuItem.Text = "1/8 bytes of file";
            // 
            // menuOptionsMenuSettings
            // 
            menuOptionsMenuSettings.BackColor = SystemColors.MenuBar;
            menuOptionsMenuSettings.DropDownItems.AddRange(new ToolStripItem[] { menuItemCreatePipeSettingsFromFileName, menuFileSettingsItemAutomaticallySaveToTemp, menuFileSettingsItemSaveSettingsToJson, 
                menuItemIncludeBlockCiphers, menuItemIncludeStreamCiphers, menuItemIncludeAeadCiphers, menuItemIncludeWrapCiphers});
            menuOptionsMenuSettings.ForeColor = SystemColors.MenuText;
            menuOptionsMenuSettings.Name = "menuOptionsMenuSettings";
            menuOptionsMenuSettings.Size = new Size(210, 22);
            menuOptionsMenuSettings.Text = "Settings";
            // 
            // menuItemCreatePipeSettingsFromFileName
            // 
            menuItemCreatePipeSettingsFromFileName.BackColor = SystemColors.Menu;
            menuItemCreatePipeSettingsFromFileName.CheckOnClick = true;
            menuItemCreatePipeSettingsFromFileName.ForeColor = SystemColors.MenuText;
            menuItemCreatePipeSettingsFromFileName.Name = "menuItemCreatePipeSettingsFromFileName";
            menuItemCreatePipeSettingsFromFileName.Size = new Size(346, 22);
            menuItemCreatePipeSettingsFromFileName.Text = "Create Pipe Settings from FileName";
            menuItemCreatePipeSettingsFromFileName.ToolTipText = "Creates Cipher Pipe, hash, encode and zip settings in Form from opened  fileName";
            // 
            // menuFileSettingsItemAutomaticallySaveToTemp
            // 
            menuFileSettingsItemAutomaticallySaveToTemp.BackColor = SystemColors.Menu;
            menuFileSettingsItemAutomaticallySaveToTemp.Checked = true;
            menuFileSettingsItemAutomaticallySaveToTemp.CheckOnClick = true;
            menuFileSettingsItemAutomaticallySaveToTemp.CheckState = CheckState.Checked;
            menuFileSettingsItemAutomaticallySaveToTemp.ForeColor = SystemColors.MenuText;
            menuFileSettingsItemAutomaticallySaveToTemp.Name = "menuFileSettingsItemAutomaticallySaveToTemp";
            menuFileSettingsItemAutomaticallySaveToTemp.Size = new Size(346, 22);
            menuFileSettingsItemAutomaticallySaveToTemp.Text = "Automatically Save to Temp";
            menuFileSettingsItemAutomaticallySaveToTemp.ToolTipText = "Don't show a save file dialog, when processimg files";
            // 
            // menuFileSettingsItemSaveSettingsToJson
            // 
            menuFileSettingsItemSaveSettingsToJson.BackColor = SystemColors.Menu;
            menuFileSettingsItemSaveSettingsToJson.CheckOnClick = true;
            menuFileSettingsItemSaveSettingsToJson.Name = "menuFileSettingsItemSaveSettingsToJson";
            menuFileSettingsItemSaveSettingsToJson.Size = new Size(346, 22);
            menuFileSettingsItemSaveSettingsToJson.Text = "Save Settings to json file";
            // 
            // menuOptionsMenuVisualModes
            // 
            menuOptionsMenuVisualModes.BackColor = SystemColors.MenuBar;
            menuOptionsMenuVisualModes.DropDownItems.AddRange(new ToolStripItem[] { menuVisualModesItemClassic, menuVisualModesItemDark, menuVisualModesItemSystem });
            menuOptionsMenuVisualModes.ForeColor = SystemColors.MenuText;
            menuOptionsMenuVisualModes.Name = "menuOptionsMenuVisualModes";
            menuOptionsMenuVisualModes.Size = new Size(210, 22);
            menuOptionsMenuVisualModes.Text = "Visual Modes";
            // 
            // menuVisualModesItemClassic
            // 
            menuVisualModesItemClassic.BackColor = SystemColors.Menu;
            menuVisualModesItemClassic.ForeColor = SystemColors.MenuText;
            menuVisualModesItemClassic.Name = "menuVisualModesItemClassic";
            menuVisualModesItemClassic.Size = new Size(180, 22);
            menuVisualModesItemClassic.Text = "Classic";
            // 
            // menuVisualModesItemDark
            // 
            menuVisualModesItemDark.BackColor = SystemColors.Menu;
            menuVisualModesItemDark.ForeColor = SystemColors.MenuText;
            menuVisualModesItemDark.Name = "menuVisualModesItemDark";
            menuVisualModesItemDark.Size = new Size(180, 22);
            menuVisualModesItemDark.Text = "Dark";
            // 
            // menuVisualModesItemSystem
            // 
            menuVisualModesItemSystem.BackColor = SystemColors.Menu;
            menuVisualModesItemSystem.ForeColor = SystemColors.MenuText;
            menuVisualModesItemSystem.Name = "menuVisualModesItemSystem";
            menuVisualModesItemSystem.Size = new Size(180, 22);
            menuVisualModesItemSystem.Text = "System";
            // 
            // menuSerialize
            // 
            menuSerialize.BackColor = SystemColors.MenuBar;
            menuSerialize.DropDownItems.AddRange(new ToolStripItem[] { menuJson, menuXml, menuRaw, toolStripMenuItem1 });
            menuSerialize.Enabled = false;
            menuSerialize.Font = new Font("Lucida Sans Typewriter", 10F);
            menuSerialize.ForeColor = SystemColors.MenuText;
            menuSerialize.Name = "menuSerialize";
            menuSerialize.ShortcutKeys = Keys.Alt | Keys.S;
            menuSerialize.Size = new Size(91, 20);
            menuSerialize.Text = "Serialize";
            // 
            // menuJson
            // 
            menuJson.BackColor = SystemColors.GradientInactiveCaption;
            menuJson.Enabled = false;
            menuJson.ForeColor = SystemColors.MenuText;
            menuJson.Name = "menuJson";
            menuJson.ShortcutKeys = Keys.Control | Keys.J;
            menuJson.Size = new Size(161, 22);
            menuJson.Text = "Json";
            // 
            // menuXml
            // 
            menuXml.BackColor = SystemColors.GradientInactiveCaption;
            menuXml.Enabled = false;
            menuXml.ForeColor = SystemColors.MenuText;
            menuXml.Name = "menuXml";
            menuXml.ShortcutKeys = Keys.Control | Keys.X;
            menuXml.Size = new Size(161, 22);
            menuXml.Text = "Xml";
            // 
            // menuRaw
            // 
            menuRaw.BackColor = SystemColors.GradientInactiveCaption;
            menuRaw.Enabled = false;
            menuRaw.ForeColor = SystemColors.MenuText;
            menuRaw.Name = "menuRaw";
            menuRaw.ShortcutKeys = Keys.Control | Keys.R;
            menuRaw.Size = new Size(161, 22);
            menuRaw.Text = "Raw";
            // 
            // toolStripMenuItem1
            // 
            toolStripMenuItem1.BackColor = SystemColors.GradientInactiveCaption;
            toolStripMenuItem1.ForeColor = SystemColors.MenuText;
            toolStripMenuItem1.Name = "toolStripMenuItem1";
            toolStripMenuItem1.Size = new Size(161, 22);
            toolStripMenuItem1.Text = "?";
            // 
            // menuHelp
            // 
            menuHelp.DropDownItems.AddRange(new ToolStripItem[] { menuAbout, menuHelpHelp });
            menuHelp.Font = new Font("Lucida Sans Typewriter", 10F);
            menuHelp.Name = "menuHelp";
            menuHelp.Size = new Size(27, 20);
            menuHelp.Text = "?";
            // 
            // menuAbout
            // 
            menuAbout.BackColor = SystemColors.Menu;
            menuAbout.Name = "menuAbout";
            menuAbout.Size = new Size(161, 22);
            menuAbout.Text = "About";
            // 
            // menuHelpHelp
            // 
            menuHelpHelp.BackColor = SystemColors.Menu;
            menuHelpHelp.Name = "menuHelpHelp";
            menuHelpHelp.ShortcutKeys = Keys.Alt | Keys.F3;
            menuHelpHelp.Size = new Size(161, 22);
            menuHelpHelp.Text = "Help";
            // 
            // menuMainAsymmetric
            // 
            menuMainAsymmetric.BackColor = SystemColors.Menu;
            menuMainAsymmetric.Enabled = false;
            menuMainAsymmetric.ForeColor = SystemColors.MenuText;
            menuMainAsymmetric.Name = "menuMainAsymmetric";
            menuMainAsymmetric.Size = new Size(178, 22);
            menuMainAsymmetric.Text = "Asymmetric";
            // 
            // menuHelpUrlFetch
            // 
            menuHelpUrlFetch.Name = "menuHelpUrlFetch";
            menuHelpUrlFetch.Size = new Size(32, 19);
            // 
            // menuOptionsMenuWindowsCharHexDecOctBin
            // 
            menuOptionsMenuWindowsCharHexDecOctBin.Name = "menuOptionsMenuWindowsCharHexDecOctBin";
            menuOptionsMenuWindowsCharHexDecOctBin.Size = new Size(32, 19);
            // 
            // menuOptionsMenuWindowsitemAbout
            // 
            menuOptionsMenuWindowsitemAbout.Name = "menuOptionsMenuWindowsitemAbout";
            menuOptionsMenuWindowsitemAbout.Size = new Size(32, 19);
            // 
            // comboBoxAlgo
            // 
            comboBoxAlgo.BackColor = SystemColors.Control;
            comboBoxAlgo.DropDownStyle = ComboBoxStyle.DropDownList;
            comboBoxAlgo.DropDownWidth = 160;
            comboBoxAlgo.Font = new Font("Lucida Sans Typewriter", 10F);
            comboBoxAlgo.ForeColor = SystemColors.GrayText;
            comboBoxAlgo.FormattingEnabled = true;
            comboBoxAlgo.Location = new Point(102, 4);
            comboBoxAlgo.Margin = new Padding(1);
            comboBoxAlgo.MaxDropDownItems = 32;
            comboBoxAlgo.Name = "comboBoxAlgo";
            comboBoxAlgo.Size = new Size(120, 23);
            comboBoxAlgo.TabIndex = 12;
            // 
            // textBoxKey
            // 
            textBoxKey.BackColor = SystemColors.ControlLightLight;
            textBoxKey.Font = new Font("Lucida Sans Typewriter", 10F);
            textBoxKey.ForeColor = SystemColors.GrayText;
            textBoxKey.Location = new Point(48, 28);
            textBoxKey.Margin = new Padding(1);
            textBoxKey.Name = "textBoxKey";
            textBoxKey.Size = new Size(688, 23);
            textBoxKey.TabIndex = 4;
            textBoxKey.Text = "ftp@ftp.cdrom.com";
            textBoxKey.TextChanged += textBoxKey_TextChanged;
            // 
            // pictureBoxKey
            // 
            pictureBoxKey.BackColor = SystemColors.Control;
            pictureBoxKey.Image = Properties.Resources.key_ring;
            pictureBoxKey.Location = new Point(6, 27);
            pictureBoxKey.Margin = new Padding(1);
            pictureBoxKey.Name = "pictureBoxKey";
            pictureBoxKey.Size = new Size(30, 30);
            pictureBoxKey.TabIndex = 3;
            pictureBoxKey.TabStop = false;
            pictureBoxKey.Click += pictureBoxKey_Click;
            // 
            // pictureBoxHash
            // 
            pictureBoxHash.Anchor = AnchorStyles.Top | AnchorStyles.Bottom | AnchorStyles.Left | AnchorStyles.Right;
            pictureBoxHash.BackColor = SystemColors.Control;
            pictureBoxHash.Image = Properties.Resources.a_hash1;
            pictureBoxHash.Location = new Point(6, 104);
            pictureBoxHash.Margin = new Padding(1);
            pictureBoxHash.Name = "pictureBoxHash";
            pictureBoxHash.Size = new Size(34, 26);
            pictureBoxHash.TabIndex = 8;
            pictureBoxHash.TabStop = false;
            pictureBoxHash.Click += Hash_Click;
            // 
            // textBoxHash
            // 
            textBoxHash.BackColor = SystemColors.Control;
            textBoxHash.Font = new Font("Lucida Sans Typewriter", 9F, FontStyle.Regular, GraphicsUnit.Point, 0);
            textBoxHash.ForeColor = SystemColors.GrayText;
            textBoxHash.Location = new Point(48, 105);
            textBoxHash.Margin = new Padding(1);
            textBoxHash.Name = "textBoxHash";
            textBoxHash.ReadOnly = true;
            textBoxHash.Size = new Size(823, 22);
            textBoxHash.TabIndex = 9;
            // 
            // buttonSetPipeline
            // 
            buttonSetPipeline.BackColor = SystemColors.Control;
            buttonSetPipeline.Font = new Font("Lucida Sans Typewriter", 10F);
            buttonSetPipeline.ForeColor = SystemColors.GrayText;
            buttonSetPipeline.Location = new Point(751, 28);
            buttonSetPipeline.Margin = new Padding(1);
            buttonSetPipeline.Name = "buttonSetPipeline";
            buttonSetPipeline.Size = new Size(120, 27);
            buttonSetPipeline.TabIndex = 5;
            buttonSetPipeline.Text = "Set Pipeline";
            buttonSetPipeline.UseVisualStyleBackColor = false;
            buttonSetPipeline.Click += SetPipeline_Click;
            // 
            // buttonReset
            // 
            buttonReset.BackColor = SystemColors.ButtonHighlight;
            buttonReset.Font = new Font("Lucida Sans Typewriter", 9.75F);
            buttonReset.ForeColor = SystemColors.GrayText;
            buttonReset.Location = new Point(874, 4);
            buttonReset.Margin = new Padding(1);
            buttonReset.Name = "buttonReset";
            buttonReset.Size = new Size(120, 27);
            buttonReset.TabIndex = 25;
            buttonReset.Text = "Reset Form";
            buttonReset.UseVisualStyleBackColor = false;
            // 
            // pictureBoxAddAlgo
            // 
            pictureBoxAddAlgo.BackColor = SystemColors.ButtonHighlight;
            pictureBoxAddAlgo.Image = Properties.Resources.AddAesArrowHover;
            pictureBoxAddAlgo.Location = new Point(223, 2);
            pictureBoxAddAlgo.Margin = new Padding(1);
            pictureBoxAddAlgo.Name = "pictureBoxAddAlgo";
            pictureBoxAddAlgo.Size = new Size(32, 27);
            pictureBoxAddAlgo.TabIndex = 13;
            pictureBoxAddAlgo.TabStop = false;
            pictureBoxAddAlgo.Click += pictureBoxAddAlgo_Click;
            // 
            // textBoxPipe
            // 
            textBoxPipe.BackColor = SystemColors.ControlLightLight;
            textBoxPipe.Font = new Font("Lucida Sans Typewriter", 10F);
            textBoxPipe.ForeColor = SystemColors.GrayText;
            textBoxPipe.Location = new Point(257, 4);
            textBoxPipe.Margin = new Padding(1);
            textBoxPipe.MaxLength = 8192;
            textBoxPipe.Name = "textBoxPipe";
            textBoxPipe.ReadOnly = true;
            textBoxPipe.Size = new Size(578, 23);
            textBoxPipe.TabIndex = 14;
            // 
            // buttonEncrypt
            // 
            buttonEncrypt.BackColor = SystemColors.ButtonFace;
            buttonEncrypt.Font = new Font("Lucida Sans Typewriter", 9.75F);
            buttonEncrypt.ForeColor = SystemColors.GrayText;
            buttonEncrypt.Location = new Point(3, 4);
            buttonEncrypt.Margin = new Padding(1);
            buttonEncrypt.Name = "buttonEncrypt";
            buttonEncrypt.Size = new Size(121, 27);
            buttonEncrypt.TabIndex = 21;
            buttonEncrypt.Text = "Encrypt";
            buttonEncrypt.UseCompatibleTextRendering = true;
            buttonEncrypt.UseVisualStyleBackColor = false;
            // 
            // buttonDecrypt
            // 
            buttonDecrypt.BackColor = SystemColors.ButtonFace;
            buttonDecrypt.Font = new Font("Lucida Sans Typewriter", 9.75F);
            buttonDecrypt.ForeColor = SystemColors.GrayText;
            buttonDecrypt.Location = new Point(135, 4);
            buttonDecrypt.Margin = new Padding(1);
            buttonDecrypt.Name = "buttonDecrypt";
            buttonDecrypt.Size = new Size(120, 27);
            buttonDecrypt.TabIndex = 22;
            buttonDecrypt.Text = "Decrypt";
            buttonDecrypt.UseCompatibleTextRendering = true;
            buttonDecrypt.UseVisualStyleBackColor = false;
            // 
            // pictureBoxDelete
            // 
            pictureBoxDelete.BackColor = SystemColors.ButtonHighlight;
            pictureBoxDelete.Image = Properties.Resources.image_delete;
            pictureBoxDelete.Location = new Point(842, 2);
            pictureBoxDelete.Margin = new Padding(1);
            pictureBoxDelete.Name = "pictureBoxDelete";
            pictureBoxDelete.Size = new Size(27, 27);
            pictureBoxDelete.TabIndex = 15;
            pictureBoxDelete.TabStop = false;
            pictureBoxDelete.Click += pictureBoxDelete_Click;
            // 
            // comboBoxCompression
            // 
            comboBoxCompression.BackColor = SystemColors.Control;
            comboBoxCompression.DropDownStyle = ComboBoxStyle.DropDownList;
            comboBoxCompression.Font = new Font("Lucida Sans Typewriter", 10F);
            comboBoxCompression.ForeColor = SystemColors.GrayText;
            comboBoxCompression.FormattingEnabled = true;
            comboBoxCompression.Items.AddRange(new object[] { "None", "BZip2", "GZip", "Zip" });
            comboBoxCompression.Location = new Point(3, 4);
            comboBoxCompression.Margin = new Padding(1);
            comboBoxCompression.MaxDropDownItems = 32;
            comboBoxCompression.Name = "comboBoxCompression";
            comboBoxCompression.Size = new Size(97, 23);
            comboBoxCompression.TabIndex = 11;
            // 
            // comboBoxEncoding
            // 
            comboBoxEncoding.BackColor = SystemColors.Control;
            comboBoxEncoding.DropDownStyle = ComboBoxStyle.DropDownList;
            comboBoxEncoding.DropDownWidth = 144;
            comboBoxEncoding.Font = new Font("Lucida Sans Typewriter", 10F);
            comboBoxEncoding.ForeColor = SystemColors.GrayText;
            comboBoxEncoding.FormattingEnabled = true;
            comboBoxEncoding.Items.AddRange(new object[] { "None", "Base16", "Hex16", "Base32", "Hex32", "Base64", "Uu", "Xx" });
            comboBoxEncoding.Location = new Point(874, 4);
            comboBoxEncoding.Margin = new Padding(1);
            comboBoxEncoding.MaxDropDownItems = 32;
            comboBoxEncoding.Name = "comboBoxEncoding";
            comboBoxEncoding.Size = new Size(120, 23);
            comboBoxEncoding.TabIndex = 16;
            // 
            // buttonRandomText
            // 
            buttonRandomText.BackColor = SystemColors.ButtonFace;
            buttonRandomText.Font = new Font("Lucida Sans Typewriter", 9.75F);
            buttonRandomText.ForeColor = SystemColors.GrayText;
            buttonRandomText.Location = new Point(372, 4);
            buttonRandomText.Margin = new Padding(1);
            buttonRandomText.Name = "buttonRandomText";
            buttonRandomText.Size = new Size(120, 27);
            buttonRandomText.TabIndex = 23;
            buttonRandomText.Text = "Random Text";
            buttonRandomText.UseVisualStyleBackColor = false;
            buttonRandomText.Click += RandomText_Click;
            // 
            // buttonHashPipe
            // 
            buttonHashPipe.BackColor = SystemColors.Control;
            buttonHashPipe.Font = new Font("Lucida Sans Typewriter", 10F);
            buttonHashPipe.ForeColor = SystemColors.GrayText;
            buttonHashPipe.Location = new Point(877, 28);
            buttonHashPipe.Margin = new Padding(1);
            buttonHashPipe.Name = "buttonHashPipe";
            buttonHashPipe.Size = new Size(120, 27);
            buttonHashPipe.TabIndex = 6;
            buttonHashPipe.Text = "Hash Pipe";
            buttonHashPipe.UseVisualStyleBackColor = false;
            buttonHashPipe.Click += Hash_Pipe_Click;
            // 
            // radioButtonListHash
            // 
            radioButtonListHash.BackColor = SystemColors.Control;
            radioButtonListHash.BorderStyle = BorderStyle.None;
            radioButtonListHash.Font = new Font("Lucida Sans Typewriter", 9F);
            radioButtonListHash.ForeColor = SystemColors.ControlText;
            radioButtonListHash.FormattingEnabled = true;
            radioButtonListHash.HorizontalExtent = 1;
            radioButtonListHash.Items.AddRange(new object[] { "BCrypt", "Blake2xs", "CShake", "Dstu7564", "Empty", "Hex", "MD5", "OpenBSDCrypt", "RipeMD256", "SCrypt", "Sha1", "Sha256", "Sha384", "Sha512", "TupleHash", "Whirlpool" });
            radioButtonListHash.Location = new Point(6, 64);
            radioButtonListHash.Margin = new Padding(1);
            radioButtonListHash.MultiColumn = true;
            radioButtonListHash.Name = "radioButtonListHash";
            radioButtonListHash.Size = new Size(996, 34);
            radioButtonListHash.Sorted = true;
            radioButtonListHash.TabIndex = 7;
            // 
            // labelInfoMessage
            // 
            labelInfoMessage.BackColor = SystemColors.Info;
            labelInfoMessage.Font = new Font("Lucida Fax", 9.25F);
            labelInfoMessage.ForeColor = SystemColors.InfoText;
            labelInfoMessage.Location = new Point(516, 4);
            labelInfoMessage.Margin = new Padding(1);
            labelInfoMessage.Name = "labelInfoMessage";
            labelInfoMessage.Size = new Size(343, 27);
            labelInfoMessage.TabIndex = 24;
            labelInfoMessage.Text = "Info Message";
            labelInfoMessage.TextAlign = ContentAlignment.MiddleCenter;
            // 
            // statusStrip
            // 
            statusStrip.Font = new Font("Lucida Sans Typewriter", 9F);
            statusStrip.Items.AddRange(new ToolStripItem[] { statusLabelSource, statusLabelMsg, statusLabelDestination });
            statusStrip.Location = new Point(0, 707);
            statusStrip.Name = "statusStrip";
            statusStrip.Size = new Size(1008, 22);
            statusStrip.TabIndex = 44;
            statusStrip.Text = "statusStrip";
            // 
            // statusLabelSource
            // 
            statusLabelSource.AutoSize = false;
            statusLabelSource.Font = new Font("Lucida Sans Typewriter", 9F);
            statusLabelSource.Margin = new Padding(0, 1, 0, 1);
            statusLabelSource.Name = "statusLabelSource";
            statusLabelSource.Size = new Size(216, 20);
            statusLabelSource.Text = "statusLabelSource";
            // 
            // statusLabelMsg
            // 
            statusLabelMsg.AutoSize = false;
            statusLabelMsg.Font = new Font("Lucida Sans Typewriter", 9F);
            statusLabelMsg.Margin = new Padding(0, 1, 0, 1);
            statusLabelMsg.Name = "statusLabelMsg";
            statusLabelMsg.Size = new Size(520, 20);
            statusLabelMsg.Text = "statusLabelMsg";
            // 
            // statusLabelDestination
            // 
            statusLabelDestination.AutoSize = false;
            statusLabelDestination.Font = new Font("Lucida Sans Typewriter", 9F);
            statusLabelDestination.Margin = new Padding(0, 1, 0, 1);
            statusLabelDestination.Name = "statusLabelDestination";
            statusLabelDestination.Size = new Size(216, 20);
            statusLabelDestination.Text = "statusLabelDestination";
            // 
            // progressBar
            // 
            progressBar.Location = new Point(0, 690);
            progressBar.Margin = new Padding(1);
            progressBar.Name = "progressBar";
            progressBar.Size = new Size(1008, 16);
            progressBar.TabIndex = 45;
            // 
            // groupBoxFiles
            // 
            groupBoxFiles.AllowDrop = true;
            groupBoxFiles.BackColor = SystemColors.Control;
            groupBoxFiles.Font = new Font("Lucida Sans Typewriter", 8F);
            groupBoxFiles.Location = new Point(0, 176);
            groupBoxFiles.Margin = new Padding(1);
            groupBoxFiles.Name = "groupBoxFiles";
            groupBoxFiles.Padding = new Padding(1);
            groupBoxFiles.Size = new Size(1008, 156);
            groupBoxFiles.TabIndex = 18;
            groupBoxFiles.TabStop = false;
            groupBoxFiles.Text = "groupBoxFiles";
            // 
            // panelPipe
            // 
            panelPipe.BackColor = SystemColors.ControlDark;
            panelPipe.BorderStyle = BorderStyle.Fixed3D;
            panelPipe.Controls.Add(comboBoxAlgo);
            panelPipe.Controls.Add(pictureBoxAddAlgo);
            panelPipe.Controls.Add(textBoxPipe);
            panelPipe.Controls.Add(pictureBoxDelete);
            panelPipe.Controls.Add(comboBoxCompression);
            panelPipe.Controls.Add(comboBoxEncoding);
            panelPipe.ForeColor = SystemColors.GrayText;
            panelPipe.Location = new Point(1, 136);
            panelPipe.Margin = new Padding(1);
            panelPipe.Name = "panelPipe";
            panelPipe.Size = new Size(1008, 38);
            panelPipe.TabIndex = 10;
            // 
            // panelButtonsMessage
            // 
            panelButtonsMessage.BackColor = SystemColors.ControlDark;
            panelButtonsMessage.BorderStyle = BorderStyle.Fixed3D;
            panelButtonsMessage.Controls.Add(buttonDecrypt);
            panelButtonsMessage.Controls.Add(buttonReset);
            panelButtonsMessage.Controls.Add(buttonEncrypt);
            panelButtonsMessage.Controls.Add(buttonRandomText);
            panelButtonsMessage.Controls.Add(labelInfoMessage);
            panelButtonsMessage.Location = new Point(1, 336);
            panelButtonsMessage.Margin = new Padding(1);
            panelButtonsMessage.Name = "panelButtonsMessage";
            panelButtonsMessage.Size = new Size(1008, 40);
            panelButtonsMessage.TabIndex = 20;
            // 
            // tabControlWithHexSrc
            // 
            tabControlWithHexSrc.BackColor = SystemColors.Control;
            tabControlWithHexSrc.Font = new Font("Lucida Sans Typewriter", 9F);
            tabControlWithHexSrc.Location = new Point(1, 380);
            tabControlWithHexSrc.Margin = new Padding(1);
            tabControlWithHexSrc.MaxLength = 1048576;
            tabControlWithHexSrc.Multiline = true;
            tabControlWithHexSrc.Name = "tabControlWithHexSrc";
            tabControlWithHexSrc.ScrollBars = ScrollBars.Vertical;
            tabControlWithHexSrc.Size = new Size(500, 306);
            tabControlWithHexSrc.TabIndex = 40;
            // 
            // tabControlWithHexDest
            // 
            tabControlWithHexDest.BackColor = SystemColors.Control;
            tabControlWithHexDest.Font = new Font("Lucida Console", 9F, FontStyle.Regular, GraphicsUnit.Point, 0);
            tabControlWithHexDest.Location = new Point(507, 380);
            tabControlWithHexDest.Margin = new Padding(1);
            tabControlWithHexDest.MaxLength = 1048576;
            tabControlWithHexDest.Multiline = true;
            tabControlWithHexDest.Name = "tabControlWithHexDest";
            tabControlWithHexDest.ScrollBars = ScrollBars.Vertical;
            tabControlWithHexDest.Size = new Size(500, 306);
            tabControlWithHexDest.TabIndex = 46;
            // 
            // comboBoxCipherModes
            // 
            comboBoxCipherModes.BackColor = SystemColors.Control;
            comboBoxCipherModes.DropDownStyle = ComboBoxStyle.DropDownList;
            comboBoxCipherModes.DropDownWidth = 144;
            comboBoxCipherModes.Font = new Font("Lucida Sans Typewriter", 10F);
            comboBoxCipherModes.FormattingEnabled = true;
            comboBoxCipherModes.Items.AddRange(new object[] { "None", "Base16", "Hex16", "Base32", "Hex32", "Base64", "Uu", "Xx" });
            comboBoxCipherModes.Location = new Point(876, 105);
            comboBoxCipherModes.Margin = new Padding(1);
            comboBoxCipherModes.MaxDropDownItems = 32;
            comboBoxCipherModes.Name = "comboBoxCipherModes";
            comboBoxCipherModes.Size = new Size(121, 23);
            comboBoxCipherModes.TabIndex = 47;
            // 
            // menuItemIncludeBlockCiphers
            // 
            menuItemIncludeBlockCiphers.BackColor = SystemColors.Menu;
            menuItemIncludeBlockCiphers.Checked = true;
            menuItemIncludeBlockCiphers.CheckOnClick = true;
            menuItemIncludeBlockCiphers.CheckState = CheckState.Checked;
            menuItemIncludeBlockCiphers.Name = "menuItemIncludeBlockCiphers";
            menuItemIncludeBlockCiphers.Size = new Size(346, 22);
            menuItemIncludeBlockCiphers.Text = "Include BlockCiphers";
            // 
            // menuItemIncludeStreamCiphers
            // 
            menuItemIncludeStreamCiphers.BackColor = SystemColors.Menu;
            menuItemIncludeStreamCiphers.Checked = false;
            menuItemIncludeStreamCiphers.CheckOnClick = true;
            menuItemIncludeStreamCiphers.CheckState = CheckState.Unchecked;
            menuItemIncludeStreamCiphers.Name = "menuItemIncludeStreamCiphers";
            menuItemIncludeStreamCiphers.Size = new Size(346, 22);
            menuItemIncludeStreamCiphers.Text = "Include StreamCiphers";
            // 
            // menuItemIncludeStreamCiphers
            // 
            menuItemIncludeAeadCiphers.BackColor = SystemColors.Menu;
            menuItemIncludeAeadCiphers.Checked = false;
            menuItemIncludeAeadCiphers.CheckOnClick = true;
            menuItemIncludeAeadCiphers.CheckState = CheckState.Unchecked;
            menuItemIncludeAeadCiphers.Name = "menuItemIncludeAeadCiphers";
            menuItemIncludeAeadCiphers.Size = new Size(346, 22);
            menuItemIncludeAeadCiphers.Text = "Include StreamCiphers";
            // 
            // menuItemIncludeStreamCiphers
            // 
            menuItemIncludeWrapCiphers.BackColor = SystemColors.Menu;
            menuItemIncludeWrapCiphers.Checked = false;
            menuItemIncludeWrapCiphers.CheckOnClick = true;
            menuItemIncludeWrapCiphers.CheckState = CheckState.Unchecked;
            menuItemIncludeWrapCiphers.Name = "menuItemIncludeWrapCiphers";
            menuItemIncludeWrapCiphers.Size = new Size(346, 22);
            menuItemIncludeWrapCiphers.Text = "Include WrapCiphers";            
            // 
            // EncryptFormMultiControls
            // 
            AutoScaleDimensions = new SizeF(7F, 16F);
            AutoScaleMode = AutoScaleMode.Font;
            BackColor = SystemColors.Control;
            ClientSize = new Size(1008, 729);
            Controls.Add(comboBoxCipherModes);
            Controls.Add(tabControlWithHexDest);
            Controls.Add(tabControlWithHexSrc);
            Controls.Add(panelButtonsMessage);
            Controls.Add(panelPipe);
            Controls.Add(groupBoxFiles);
            Controls.Add(progressBar);
            Controls.Add(statusStrip);
            Controls.Add(radioButtonListHash);
            Controls.Add(buttonHashPipe);
            Controls.Add(buttonSetPipeline);
            Controls.Add(textBoxHash);
            Controls.Add(pictureBoxHash);
            Controls.Add(pictureBoxKey);
            Controls.Add(textBoxKey);
            Controls.Add(menuStripEncrypt);
            Font = new Font("Lucida Sans Unicode", 9F, FontStyle.Regular, GraphicsUnit.Point, 0);
            FormBorderStyle = FormBorderStyle.FixedSingle;
            Icon = (Icon)resources.GetObject("$this.Icon");
            MainMenuStrip = menuStripEncrypt;
            Margin = new Padding(3, 2, 3, 2);
            MaximizeBox = false;
            MaximumSize = new Size(1024, 768);
            MinimizeBox = false;
            Name = "EncryptFormMultiControls";
            Opacity = 0.96D;
            Text = "EncryptFormMultiControls";
            FormClosed += menuFileExit_Close;
            menuStripEncrypt.ResumeLayout(false);
            menuStripEncrypt.PerformLayout();
            ((System.ComponentModel.ISupportInitialize)enumOptionsBindingSource).EndInit();
            ((System.ComponentModel.ISupportInitialize)pictureBoxKey).EndInit();
            ((System.ComponentModel.ISupportInitialize)pictureBoxHash).EndInit();
            ((System.ComponentModel.ISupportInitialize)pictureBoxAddAlgo).EndInit();
            ((System.ComponentModel.ISupportInitialize)pictureBoxDelete).EndInit();
            statusStrip.ResumeLayout(false);
            statusStrip.PerformLayout();
            panelPipe.ResumeLayout(false);
            panelPipe.PerformLayout();
            panelButtonsMessage.ResumeLayout(false);
            ResumeLayout(false);
            PerformLayout();
        }

        #endregion
        private BindingSource enumOptionsBindingSource;
        protected internal PictureBox pictureBoxKey;
        protected internal PictureBox pictureBoxHash;
        protected internal TextBox textBoxHash;
        protected internal Button buttonSetPipeline;
        protected internal ComboBox comboBoxCompression;
        protected internal Button buttonHashPipe;
        protected internal Controls.RadioButtonList radioButtonListHash;
        protected internal MenuStrip menuStripEncrypt;
        protected internal ToolStripMenuItem toolMenuMain;
        protected internal ToolStripMenuItem menuFileOpen;
        protected internal ToolStripMenuItem menuMainDecrypt;
        protected internal ToolStripMenuItem menuFileExit;
        protected internal ToolStripMenuItem menuCompression;
        internal  ToolStripMenuItem zmenuBZip2;
        internal  ToolStripMenuItem zmenuZip;
        internal  ToolStripMenuItem zmenu7z;
        internal  ToolStripMenuItem zmenuGZip;
        internal  ToolStripMenuItem zmenuNone;
        internal  ToolStripMenuItem menuEncoding;
        internal  ToolStripMenuItem menuEncBase16;
        internal  ToolStripMenuItem menuEncHex16;
        internal  ToolStripMenuItem menuEncBase32;
        internal  ToolStripMenuItem menuEncHex32;
        protected internal ComboBox comboBoxAlgo;
        protected internal Button buttonReset;
        protected internal PictureBox pictureBoxAddAlgo;
        protected internal TextBox textBoxPipe;
        protected internal ToolStripMenuItem menuMainSave;        
        protected internal ToolStripMenuItem menuMainEncrypt;
        protected internal ToolStripMenuItem menuMainReset;
        protected internal ToolStripMenuItem menuMainRandomText;
        protected internal ToolStripMenuItem menuMainHashKey;
        protected internal ToolStripMenuItem menuMainSetPipe;
        protected internal ToolStripSeparator menuMainSeperator0;
        protected internal ToolStripSeparator menuMainSeperator1;
        protected internal ToolStripSeparator menuMainSeperator2;
        protected internal ToolStripSeparator menuMainSeperator3;
        protected internal Button buttonEncrypt;
        protected internal Button buttonDecrypt;
        internal ToolStripMenuItem menuEncNone;
        protected internal PictureBox pictureBoxDelete;
        protected internal ComboBox comboBoxEncoding;
        protected internal Button buttonRandomText;
        internal ToolStripMenuItem menuMainHashPipe;
        internal ToolStripMenuItem menuEncBase64;
        internal ToolStripMenuItem menuEncUu;
        internal ToolStripMenuItem menuHash;
        internal ToolStripMenuItem menuHashBCrypt;
        internal ToolStripMenuItem menuEncXx;
        internal ToolStripMenuItem menuSerialize;
        internal ToolStripMenuItem menuJson;
        internal ToolStripMenuItem menuXml;
        internal ToolStripMenuItem menuRaw;
        internal ToolStripMenuItem menuHashSCrypt;
        internal ToolStripMenuItem menuHashMD5;
        internal ToolStripMenuItem menuHashOct;
        internal ToolStripMenuItem menuHashSha1;
        internal ToolStripMenuItem menuHashSha512;
        internal ToolStripMenuItem menuHashOpenBSDCrypt;
        internal ToolStripMenuItem menuHashSha256;
        internal ToolStripMenuItem menuHashHex;
        internal ToolStripMenuItem menuHelp;
        internal ToolStripMenuItem menuAbout;
        internal ToolStripMenuItem menuHelpHelp;
        internal ToolStripMenuItem menuHashSha384;
        internal ToolStripMenuItem menuHashRipeMD256;
        internal ToolStripMenuItem menuHashWhirlpool;
        internal ToolStripMenuItem menuHashBlake2xs;
        internal ToolStripMenuItem menuHashDstu7564;
        internal ToolStripMenuItem menuHashCShake;
        internal ToolStripMenuItem menuHashTupleHash;
        private Label labelInfoMessage;
        private StatusStrip statusStrip;
        private ToolStripStatusLabel statusLabelSource;
        private ToolStripStatusLabel statusLabelMsg;
        private ToolStripStatusLabel statusLabelDestination;
        private ToolStripMenuItem optionsToolStripMenuItem;
        private ToolStripMenuItem verifyEncryptionToolStripMenuItem;
        private ToolStripMenuItem sha512ToolStripMenuItem;
        private ToolStripMenuItem bytesOfFileToolStripMenuItem;
        internal TextBox textBoxKey;
        private ProgressBar progressBar;
        private ToolStripMenuItem menuOptionsMenuSettings;
        private ToolStripMenuItem menuItemCreatePipeSettingsFromFileName;
        private ToolStripMenuItem menuFileSettingsItemAutomaticallySaveToTemp;
        private Controls.GroupBoxFiles groupBoxFiles;
        private Panel panelPipe;
        private Panel panelButtonsMessage;
        private TextBox tabControlWithHexSrc;
        private TextBox tabControlWithHexDest;
        internal ToolStripMenuItem menuOptionsMenuWindowsCharHexDecOctBin;
        internal ToolStripMenuItem menuOptionsMenuWindowsitemAbout;
        protected internal ToolStripMenuItem menuMainDownloadImage;
        internal ToolStripMenuItem menuHelpUrlFetch;
        private ToolStripMenuItem toolStripMenuItem1;     
        internal ToolStripMenuItem menuEncHex64;
        private ToolStripMenuItem cipherModeToolStripMenuItem;
        private ToolStripMenuItem menuCipherModeItemCBC;
        private ToolStripMenuItem menuCipherModeItemCCM;
        private ToolStripMenuItem menuCipherModeItemCFB;
        private ToolStripMenuItem menuCipherModeItemCTS;
        private ToolStripMenuItem menuCipherModeItemEAX;
        private ToolStripMenuItem menuCipherModeItemECB;
        private ToolStripMenuItem menuCipherModeItemGOFB;
        protected internal ComboBox comboBoxCipherModes;
        internal ToolStripMenuItem menuEncAscii85;
        internal ToolStripMenuItem menuHashEmpty;
        private ToolStripSeparator menuHashSeparator0;
        private ToolStripSeparator menuHashSeparator1;
        private ToolStripSeparator menuHashSeparator2;
        private ToolStripSeparator menuHashSeparator3;
        private ToolStripSeparator menuHashSeparator4;
        private ToolStripMenuItem menuOptionsMenuModes;
        protected internal ToolStripMenuItem menuMainFormComplex;
        protected internal ToolStripMenuItem menuMainFormSimple;

        protected internal ToolStripMenuItem menuMainFormAeadCipher;
        private ToolStripMenuItem menuMainAsymmetric;
        protected internal ToolStripMenuItem menuMainFormOneTwoThreeFish;
        private ToolStripMenuItem menuMainFormZenMatrix;
        private ToolStripMenuItem menuOptionsMenuVisualModes;
        private ToolStripMenuItem menuVisualModesItemClassic;
        private ToolStripMenuItem menuVisualModesItemDark;
        private ToolStripMenuItem menuVisualModesItemSystem;
        private ToolStripMenuItem menuOptionsItemsWarnings;
        private ToolStripMenuItem warnOnEmptyPipeToolStripMenuItem;
        private ToolStripMenuItem warnOnDoubleZippingToolStripMenuItem;
        private ToolStripMenuItem menuFileSettingsItemSaveSettingsToJson;
        private ToolStripMenuItem menuItemIncludeBlockCiphers;
        private ToolStripMenuItem menuItemIncludeStreamCiphers;
        private ToolStripMenuItem menuItemIncludeAeadCiphers;
        private ToolStripMenuItem menuItemIncludeWrapCiphers;
    }


}
