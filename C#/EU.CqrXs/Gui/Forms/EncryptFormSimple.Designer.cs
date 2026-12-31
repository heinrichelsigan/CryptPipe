using System.Windows.Forms;

namespace EU.CqrXs.Gui.Forms
{

    partial class EncryptFormSimple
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
            System.ComponentModel.ComponentResourceManager resources = new System.ComponentModel.ComponentResourceManager(typeof(EncryptFormSimple));
            menuStripEncrypt = new MenuStrip();
            toolMenuMain = new ToolStripMenuItem();
            menuFileOpen = new ToolStripMenuItem();
            menuMainSave = new ToolStripMenuItem();
            toolStripSeparator2 = new ToolStripSeparator();
            menuMainSetPipe = new ToolStripMenuItem();
            menuMainHashPipe = new ToolStripMenuItem();
            toolStripSeparator3 = new ToolStripSeparator();
            menuMainEncrypt = new ToolStripMenuItem();
            menuMainDecrypt = new ToolStripMenuItem();
            menuMainDownloadImage = new ToolStripMenuItem();
            menuMainRandomText = new ToolStripMenuItem();
            menuMainReset = new ToolStripMenuItem();
            toolStripSeparator1 = new ToolStripSeparator();
            menuFileExit = new ToolStripMenuItem();
            cipherModeToolStripMenuItem = new ToolStripMenuItem();
            menuCipherModeItemCBC = new ToolStripMenuItem();
            menuCipherModeItemCCM = new ToolStripMenuItem();
            menuCipherModeItemCFB = new ToolStripMenuItem();
            menuCipherModeItemCTS = new ToolStripMenuItem();
            menuCipherModeItemEAX = new ToolStripMenuItem();
            menuCipherModeItemECB = new ToolStripMenuItem();
            menuCipherModeItemGOFB = new ToolStripMenuItem();
            menuForms = new ToolStripMenuItem();
            menuMainItemSimple = new ToolStripMenuItem();
            menuMainComplex = new ToolStripMenuItem();
            menuMainItemOneTwoThreeFish = new ToolStripMenuItem();
            menuMainZenMatrix = new ToolStripMenuItem();
            optionsToolStripMenuItem = new ToolStripMenuItem();
            menuOptionsItemsWarnings = new ToolStripMenuItem();
            warnOnEmptyPipeToolStripMenuItem = new ToolStripMenuItem();
            warnOnDoubleZippingToolStripMenuItem = new ToolStripMenuItem();
            verifyEncryptionToolStripMenuItem = new ToolStripMenuItem();
            sha512ToolStripMenuItem = new ToolStripMenuItem();
            bytesOfFileToolStripMenuItem = new ToolStripMenuItem();
            menuOptionsMenuFileSettings = new ToolStripMenuItem();
            menuItemCreatePipeSettingsFromFileName = new ToolStripMenuItem();
            menuFileSettingsItemAutomaticallySaveToTemp = new ToolStripMenuItem();
            menuFileSettingsItemSaveSettingsToJson = new ToolStripMenuItem();
            menuItemIncludeCiphers = new ToolStripMenuItem();
            menuItemIncludeBlockCiphers = new ToolStripMenuItem();
            menuItemIncludeStreamCiphers = new ToolStripMenuItem();
            menuItemIncludeAeadCiphers = new ToolStripMenuItem();
            menuItemIncludeWrapCiphers = new ToolStripMenuItem();
            menuOptionsMenuVisualModes = new ToolStripMenuItem();
            menuVisualModesItemClassic = new ToolStripMenuItem();
            menuVisualModesItemDark = new ToolStripMenuItem();
            menuVisualModesItemSystem = new ToolStripMenuItem();
            menuHelp = new ToolStripMenuItem();
            menuAbout = new ToolStripMenuItem();
            menuHelpHelp = new ToolStripMenuItem();
            menuHelpUrlFetch = new ToolStripMenuItem();
            menuOptionsMenuWindowsCharHexDecOctBin = new ToolStripMenuItem();
            menuOptionsMenuWindowsitemAbout = new ToolStripMenuItem();
            enumOptionsBindingSource = new BindingSource(components);
            textBoxKey = new TextBox();
            pictureBoxKey = new PictureBox();
            buttonSetPipeline = new Button();
            buttonReset = new Button();
            textBoxPipe = new TextBox();
            buttonEncrypt = new Button();
            buttonDecrypt = new Button();
            pictureBoxDelete = new PictureBox();
            buttonRandomText = new Button();
            buttonHashPipe = new Button();
            labelInfoMessage = new Label();
            statusStrip = new StatusStrip();
            statusLabelSource = new ToolStripStatusLabel();
            statusLabelMsg = new ToolStripStatusLabel();
            statusLabelDestination = new ToolStripStatusLabel();
            groupBoxFiles = new EU.CqrXs.Gui.Controls.GroupBoxFiles();
            panelButtonsMessage = new Panel();
            tabControlWithHexSrc = new TextBox();
            tabControlWithHexDest = new TextBox();
            comboBoxCompression = new ComboBox();
            comboBoxEncoding = new ComboBox();
            comboBoxAlgo = new ComboBox();
            pictureBoxAddAlgo = new PictureBox();
            comboBoxCipherModes = new ComboBox();
            menuStripEncrypt.SuspendLayout();
            ((System.ComponentModel.ISupportInitialize)enumOptionsBindingSource).BeginInit();
            ((System.ComponentModel.ISupportInitialize)pictureBoxKey).BeginInit();
            ((System.ComponentModel.ISupportInitialize)pictureBoxDelete).BeginInit();
            statusStrip.SuspendLayout();
            panelButtonsMessage.SuspendLayout();
            ((System.ComponentModel.ISupportInitialize)pictureBoxAddAlgo).BeginInit();
            SuspendLayout();
            // 
            // menuStripEncrypt
            // 
            menuStripEncrypt.AllowMerge = false;
            menuStripEncrypt.BackColor = SystemColors.MenuBar;
            menuStripEncrypt.Font = new Font("Lucida Sans Typewriter", 9F);
            menuStripEncrypt.Items.AddRange(new ToolStripItem[] { toolMenuMain, cipherModeToolStripMenuItem, menuForms, optionsToolStripMenuItem, menuHelp });
            menuStripEncrypt.Location = new Point(0, 0);
            menuStripEncrypt.Name = "menuStripEncrypt";
            menuStripEncrypt.Padding = new Padding(3, 2, 2, 2);
            menuStripEncrypt.Size = new Size(1004, 24);
            menuStripEncrypt.TabIndex = 0;
            menuStripEncrypt.Text = "menuStripEncrypt";
            // 
            // toolMenuMain
            // 
            toolMenuMain.DropDownItems.AddRange(new ToolStripItem[] { menuFileOpen, menuMainSave, toolStripSeparator2, menuMainSetPipe, menuMainHashPipe, toolStripSeparator3, menuMainEncrypt, menuMainDecrypt, menuMainDownloadImage, menuMainRandomText, menuMainReset, toolStripSeparator1, menuFileExit });
            toolMenuMain.Font = new Font("Lucida Sans Typewriter", 10F);
            toolMenuMain.ForeColor = SystemColors.MenuText;
            toolMenuMain.Name = "toolMenuMain";
            toolMenuMain.Size = new Size(51, 20);
            toolMenuMain.Text = "Main";
            // 
            // menuFileOpen
            // 
            menuFileOpen.BackColor = SystemColors.Menu;
            menuFileOpen.ForeColor = SystemColors.MenuText;
            menuFileOpen.Name = "menuFileOpen";
            menuFileOpen.ShortcutKeys = Keys.Control | Keys.O;
            menuFileOpen.Size = new Size(170, 22);
            menuFileOpen.Text = "Open";
            menuFileOpen.Click += menuFileOpen_Click;
            // 
            // menuMainSave
            // 
            menuMainSave.BackColor = SystemColors.Menu;
            menuMainSave.ForeColor = SystemColors.MenuText;
            menuMainSave.Name = "menuMainSave";
            menuMainSave.ShortcutKeys = Keys.Control | Keys.S;
            menuMainSave.Size = new Size(170, 22);
            menuMainSave.Text = "Save";
            menuMainSave.Click += menuMainSave_Click;
            // 
            // toolStripSeparator2
            // 
            toolStripSeparator2.BackColor = SystemColors.Menu;
            toolStripSeparator2.ForeColor = SystemColors.MenuText;
            toolStripSeparator2.Name = "toolStripSeparator2";
            toolStripSeparator2.Size = new Size(167, 6);
            // 
            // menuMainSetPipe
            // 
            menuMainSetPipe.BackColor = SystemColors.Menu;
            menuMainSetPipe.ForeColor = SystemColors.MenuText;
            menuMainSetPipe.Name = "menuMainSetPipe";
            menuMainSetPipe.Size = new Size(170, 22);
            menuMainSetPipe.Text = "Set Pipe";
            menuMainSetPipe.Click += SetPipeline_Click;
            // 
            // menuMainHashPipe
            // 
            menuMainHashPipe.BackColor = SystemColors.Menu;
            menuMainHashPipe.ForeColor = SystemColors.MenuText;
            menuMainHashPipe.Name = "menuMainHashPipe";
            menuMainHashPipe.Size = new Size(170, 22);
            menuMainHashPipe.Text = "Hash Pipe";
            menuMainHashPipe.Click += Hash_Pipe_Click;
            // 
            // toolStripSeparator3
            // 
            toolStripSeparator3.BackColor = SystemColors.Menu;
            toolStripSeparator3.ForeColor = SystemColors.MenuHighlight;
            toolStripSeparator3.Name = "toolStripSeparator3";
            toolStripSeparator3.Size = new Size(167, 6);
            // 
            // menuMainEncrypt
            // 
            menuMainEncrypt.BackColor = SystemColors.Menu;
            menuMainEncrypt.ForeColor = SystemColors.MenuText;
            menuMainEncrypt.Name = "menuMainEncrypt";
            menuMainEncrypt.Size = new Size(170, 22);
            menuMainEncrypt.Text = "Encrypt";
            // 
            // menuMainDecrypt
            // 
            menuMainDecrypt.BackColor = SystemColors.Menu;
            menuMainDecrypt.ForeColor = SystemColors.MenuText;
            menuMainDecrypt.Name = "menuMainDecrypt";
            menuMainDecrypt.Size = new Size(170, 22);
            menuMainDecrypt.Text = "Decrypt";
            // 
            // menuMainDownloadImage
            // 
            menuMainDownloadImage.BackColor = SystemColors.Menu;
            menuMainDownloadImage.ForeColor = SystemColors.MenuText;
            menuMainDownloadImage.Name = "menuMainDownloadImage";
            menuMainDownloadImage.Size = new Size(170, 22);
            menuMainDownloadImage.Text = "Ramdom Image";
            menuMainDownloadImage.Click += LoadImage_Click;
            // 
            // menuMainRandomText
            // 
            menuMainRandomText.BackColor = SystemColors.Menu;
            menuMainRandomText.ForeColor = SystemColors.MenuText;
            menuMainRandomText.Name = "menuMainRandomText";
            menuMainRandomText.Size = new Size(170, 22);
            menuMainRandomText.Text = "Random Text";
            menuMainRandomText.Click += RandomText_Click;
            // 
            // menuMainReset
            // 
            menuMainReset.BackColor = SystemColors.Menu;
            menuMainReset.ForeColor = SystemColors.MenuText;
            menuMainReset.Name = "menuMainReset";
            menuMainReset.Size = new Size(170, 22);
            menuMainReset.Text = "Reset";
            // 
            // toolStripSeparator1
            // 
            toolStripSeparator1.BackColor = SystemColors.Menu;
            toolStripSeparator1.ForeColor = SystemColors.MenuHighlight;
            toolStripSeparator1.Name = "toolStripSeparator1";
            toolStripSeparator1.Size = new Size(167, 6);
            // 
            // menuFileExit
            // 
            menuFileExit.BackColor = SystemColors.Menu;
            menuFileExit.ForeColor = SystemColors.MenuText;
            menuFileExit.Name = "menuFileExit";
            menuFileExit.ShortcutKeys = Keys.Alt | Keys.F4;
            menuFileExit.Size = new Size(170, 22);
            menuFileExit.Text = "Exit";
            menuFileExit.Click += menuFileExit_Click;
            // 
            // cipherModeToolStripMenuItem
            // 
            cipherModeToolStripMenuItem.BackColor = SystemColors.Menu;
            cipherModeToolStripMenuItem.DropDownItems.AddRange(new ToolStripItem[] { menuCipherModeItemCBC, menuCipherModeItemCCM, menuCipherModeItemCFB, menuCipherModeItemCTS, menuCipherModeItemEAX, menuCipherModeItemECB, menuCipherModeItemGOFB });
            cipherModeToolStripMenuItem.Font = new Font("Lucida Sans Typewriter", 10F);
            cipherModeToolStripMenuItem.ForeColor = SystemColors.MenuText;
            cipherModeToolStripMenuItem.Name = "cipherModeToolStripMenuItem";
            cipherModeToolStripMenuItem.Size = new Size(99, 20);
            cipherModeToolStripMenuItem.Text = "CipherMode";
            // 
            // menuCipherModeItemCBC
            // 
            menuCipherModeItemCBC.BackColor = SystemColors.Menu;
            menuCipherModeItemCBC.ForeColor = SystemColors.MenuText;
            menuCipherModeItemCBC.Name = "menuCipherModeItemCBC";
            menuCipherModeItemCBC.Size = new Size(106, 22);
            menuCipherModeItemCBC.Text = "CBC";
            // 
            // menuCipherModeItemCCM
            // 
            menuCipherModeItemCCM.BackColor = SystemColors.GradientInactiveCaption;
            menuCipherModeItemCCM.Enabled = false;
            menuCipherModeItemCCM.ForeColor = SystemColors.MenuText;
            menuCipherModeItemCCM.Name = "menuCipherModeItemCCM";
            menuCipherModeItemCCM.Size = new Size(106, 22);
            menuCipherModeItemCCM.Text = "CCM";
            // 
            // menuCipherModeItemCFB
            // 
            menuCipherModeItemCFB.BackColor = SystemColors.Menu;
            menuCipherModeItemCFB.Checked = true;
            menuCipherModeItemCFB.CheckState = CheckState.Checked;
            menuCipherModeItemCFB.ForeColor = SystemColors.MenuText;
            menuCipherModeItemCFB.Name = "menuCipherModeItemCFB";
            menuCipherModeItemCFB.Size = new Size(106, 22);
            menuCipherModeItemCFB.Text = "CFB";
            // 
            // menuCipherModeItemCTS
            // 
            menuCipherModeItemCTS.BackColor = SystemColors.Menu;
            menuCipherModeItemCTS.ForeColor = SystemColors.MenuText;
            menuCipherModeItemCTS.Name = "menuCipherModeItemCTS";
            menuCipherModeItemCTS.Size = new Size(106, 22);
            menuCipherModeItemCTS.Text = "CTS";
            // 
            // menuCipherModeItemEAX
            // 
            menuCipherModeItemEAX.BackColor = SystemColors.GradientInactiveCaption;
            menuCipherModeItemEAX.Enabled = false;
            menuCipherModeItemEAX.ForeColor = SystemColors.MenuText;
            menuCipherModeItemEAX.Name = "menuCipherModeItemEAX";
            menuCipherModeItemEAX.Size = new Size(106, 22);
            menuCipherModeItemEAX.Text = "EAX";
            // 
            // menuCipherModeItemECB
            // 
            menuCipherModeItemECB.BackColor = SystemColors.Menu;
            menuCipherModeItemECB.Checked = true;
            menuCipherModeItemECB.CheckState = CheckState.Checked;
            menuCipherModeItemECB.ForeColor = SystemColors.MenuText;
            menuCipherModeItemECB.Name = "menuCipherModeItemECB";
            menuCipherModeItemECB.Size = new Size(106, 22);
            menuCipherModeItemECB.Text = "ECB";
            // 
            // menuCipherModeItemGOFB
            // 
            menuCipherModeItemGOFB.BackColor = SystemColors.Menu;
            menuCipherModeItemGOFB.ForeColor = SystemColors.MenuText;
            menuCipherModeItemGOFB.Name = "menuCipherModeItemGOFB";
            menuCipherModeItemGOFB.Size = new Size(106, 22);
            menuCipherModeItemGOFB.Text = "GOFB";
            // 
            // menuForms
            // 
            menuForms.BackColor = SystemColors.Menu;
            menuForms.DropDownItems.AddRange(new ToolStripItem[] { menuMainItemSimple, menuMainComplex, menuMainItemOneTwoThreeFish, menuMainZenMatrix });
            menuForms.Font = new Font("Lucida Sans Typewriter", 10F);
            menuForms.ForeColor = SystemColors.MenuText;
            menuForms.Name = "menuForms";
            menuForms.Size = new Size(59, 20);
            menuForms.Text = "Forms";
            // 
            // menuMainItemSimple
            // 
            menuMainItemSimple.BackColor = SystemColors.GradientInactiveCaption;
            menuMainItemSimple.Checked = true;
            menuMainItemSimple.CheckState = CheckState.Checked;
            menuMainItemSimple.Enabled = false;
            menuMainItemSimple.ForeColor = SystemColors.MenuText;
            menuMainItemSimple.ImageAlign = ContentAlignment.MiddleLeft;
            menuMainItemSimple.Name = "menuMainItemSimple";
            menuMainItemSimple.Size = new Size(170, 22);
            menuMainItemSimple.Text = "Simple Mode";
            // 
            // menuMainComplex
            // 
            menuMainComplex.BackColor = SystemColors.Menu;
            menuMainComplex.ForeColor = SystemColors.MenuText;
            menuMainComplex.ImageAlign = ContentAlignment.MiddleLeft;
            menuMainComplex.Name = "menuMainComplex";
            menuMainComplex.Size = new Size(170, 22);
            menuMainComplex.Text = "Complex Mode";            
            // 
            // menuMainItemOneTwoThreeFish
            // 
            menuMainItemOneTwoThreeFish.BackColor = SystemColors.Menu;
            menuMainItemOneTwoThreeFish.ForeColor = SystemColors.MenuText;
            menuMainItemOneTwoThreeFish.ImageAlign = ContentAlignment.MiddleLeft;
            menuMainItemOneTwoThreeFish.Name = "menuMainItemOneTwoThreeFish";
            menuMainItemOneTwoThreeFish.Size = new Size(170, 22);
            menuMainItemOneTwoThreeFish.Text = "123-Fish";
            // 
            // menuMainZenMatrix
            // 
            menuMainZenMatrix.BackColor = SystemColors.Menu;
            menuMainZenMatrix.ForeColor = SystemColors.MenuText;
            menuMainZenMatrix.Name = "menuMainZenMatrix";
            menuMainZenMatrix.Size = new Size(170, 22);
            menuMainZenMatrix.Text = "ZenMatrix";           
            // 
            // menuItemIncludeBlockCiphers
            // 
            menuItemIncludeBlockCiphers.BackColor = SystemColors.Menu;
            menuItemIncludeBlockCiphers.CheckOnClick = true;
            menuItemIncludeBlockCiphers.Checked = true;
            menuItemIncludeBlockCiphers.CheckState = CheckState.Checked;
            menuItemIncludeBlockCiphers.Name = "menuItemIncludeBlockCiphers";
            menuItemIncludeBlockCiphers.Size = new Size(346, 22);
            menuItemIncludeBlockCiphers.Text = "Include BlockCiphers";
            // 
            // menuItemIncludeStreamCiphers
            // 
            menuItemIncludeStreamCiphers.BackColor = SystemColors.Menu;
            menuItemIncludeStreamCiphers.CheckOnClick = true;
            menuItemIncludeStreamCiphers.Checked = true;
            menuItemIncludeStreamCiphers.CheckState = CheckState.Checked;
            menuItemIncludeStreamCiphers.Name = "menuItemIncludeStreamCiphers";
            menuItemIncludeStreamCiphers.Size = new Size(346, 22);
            menuItemIncludeStreamCiphers.Text = "Include StreamCiphers";
            // 
            // menuItemIncludeAeadCiphers
            // 
            menuItemIncludeAeadCiphers.BackColor = SystemColors.Menu;
            menuItemIncludeAeadCiphers.CheckOnClick = true;
            menuItemIncludeAeadCiphers.Checked = true;
            menuItemIncludeAeadCiphers.CheckState = CheckState.Checked;
            menuItemIncludeAeadCiphers.Name = "menuItemIncludeAeadCiphers";
            menuItemIncludeAeadCiphers.Size = new Size(346, 22);
            menuItemIncludeAeadCiphers.Text = "Include AeadCiphers";
            // 
            // menuItemIncludeWrapCiphers
            // 
            menuItemIncludeWrapCiphers.BackColor = SystemColors.Menu;
            menuItemIncludeWrapCiphers.CheckOnClick = true;
            menuItemIncludeWrapCiphers.Checked = true;
            menuItemIncludeAeadCiphers.CheckState = CheckState.Checked;
            menuItemIncludeWrapCiphers.Name = "menuItemIncludeWrapCiphers";
            menuItemIncludeWrapCiphers.Size = new Size(346, 22);
            menuItemIncludeWrapCiphers.Text = "Include WrapCiphers";
            // 
            // menuItemIncludeCiphers
            // 
            menuItemIncludeCiphers.BackColor = SystemColors.Menu;
            menuItemIncludeCiphers.CheckOnClick = true;
            menuItemIncludeCiphers.Name = "menuItemIncludeStreamCiphers";
            menuItemIncludeCiphers.DropDownItems.AddRange(new ToolStripItem[] { menuItemIncludeBlockCiphers, menuItemIncludeStreamCiphers, menuItemIncludeAeadCiphers, menuItemIncludeWrapCiphers });
            menuItemIncludeCiphers.Size = new Size(346, 22);
            menuItemIncludeCiphers.Text = "Include Ciphers";
            // 
            // optionsToolStripMenuItem
            // 
            optionsToolStripMenuItem.BackColor = SystemColors.MenuBar;
            optionsToolStripMenuItem.DropDownItems.AddRange(new ToolStripItem[] { menuOptionsItemsWarnings, verifyEncryptionToolStripMenuItem, menuOptionsMenuFileSettings, menuItemIncludeCiphers, menuOptionsMenuVisualModes });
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
            warnOnDoubleZippingToolStripMenuItem.Name = "warnOnDoubleZippingToolStripMenuItem";
            warnOnDoubleZippingToolStripMenuItem.Size = new Size(250, 22);
            warnOnDoubleZippingToolStripMenuItem.Text = "Warn on double zipping";
            warnOnDoubleZippingToolStripMenuItem.ToolTipText = "Warn, when zipping an already zipped or strong compressed file";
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
            // menuOptionsMenuFileSettings
            // 
            menuOptionsMenuFileSettings.BackColor = SystemColors.MenuBar;
            menuOptionsMenuFileSettings.DropDownItems.AddRange(new ToolStripItem[] { menuItemCreatePipeSettingsFromFileName, menuFileSettingsItemAutomaticallySaveToTemp, menuFileSettingsItemSaveSettingsToJson });
            menuOptionsMenuFileSettings.ForeColor = SystemColors.MenuText;
            menuOptionsMenuFileSettings.Name = "menuOptionsMenuFileSettings";
            menuOptionsMenuFileSettings.Size = new Size(210, 22);
            menuOptionsMenuFileSettings.Text = "Settings";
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
            menuVisualModesItemClassic.Size = new Size(130, 22);
            menuVisualModesItemClassic.Text = "Classic";
            // 
            // menuVisualModesItemDark
            // 
            menuVisualModesItemDark.BackColor = SystemColors.Menu;
            menuVisualModesItemDark.ForeColor = SystemColors.MenuText;
            menuVisualModesItemDark.Name = "menuVisualModesItemDark";
            menuVisualModesItemDark.Size = new Size(130, 22);
            menuVisualModesItemDark.Text = "Dark";
            // 
            // menuVisualModesItemSystem
            // 
            menuVisualModesItemSystem.BackColor = SystemColors.Menu;
            menuVisualModesItemSystem.ForeColor = SystemColors.MenuText;
            menuVisualModesItemSystem.Name = "menuVisualModesItemSystem";
            menuVisualModesItemSystem.Size = new Size(130, 22);
            menuVisualModesItemSystem.Text = "System";
            // 
            // menuHelp
            // 
            menuHelp.BackColor = SystemColors.MenuBar;
            menuHelp.DropDownItems.AddRange(new ToolStripItem[] { menuAbout, menuHelpHelp });
            menuHelp.Font = new Font("Lucida Sans Typewriter", 10F);
            menuHelp.ForeColor = SystemColors.MenuText;
            menuHelp.Name = "menuHelp";
            menuHelp.Size = new Size(27, 20);
            menuHelp.Text = "?";
            // 
            // menuAbout
            // 
            menuAbout.BackColor = SystemColors.Menu;
            menuAbout.ForeColor = SystemColors.MenuText;
            menuAbout.Name = "menuAbout";
            menuAbout.Size = new Size(161, 22);
            menuAbout.Text = "About";
            // 
            // menuHelpHelp
            // 
            menuHelpHelp.BackColor = SystemColors.Menu;
            menuHelpHelp.ForeColor = SystemColors.MenuText;
            menuHelpHelp.Name = "menuHelpHelp";
            menuHelpHelp.ShortcutKeys = Keys.Alt | Keys.F3;
            menuHelpHelp.Size = new Size(161, 22);
            menuHelpHelp.Text = "Help";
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
            // textBoxKey
            // 
            textBoxKey.BackColor = SystemColors.ControlLightLight;
            textBoxKey.Font = new Font("Lucida Sans Typewriter", 10F);
            textBoxKey.Location = new Point(48, 27);
            textBoxKey.Margin = new Padding(1);
            textBoxKey.Name = "textBoxKey";
            textBoxKey.PasswordChar = '*';
            textBoxKey.Size = new Size(581, 23);
            textBoxKey.TabIndex = 4;
            textBoxKey.Text = "ftp@ftp.cdrom.com";
            textBoxKey.TextChanged += textBoxKey_TextChanged;
            textBoxKey.Leave += texxtBoxKey_Leave;
            textBoxKey.MouseLeave += textBoxKey_MouseLeave;
            // 
            // pictureBoxKey
            // 
            pictureBoxKey.BackColor = SystemColors.Control;
            pictureBoxKey.Image = Properties.Resources.key_ring;
            pictureBoxKey.Location = new Point(8, 24);
            pictureBoxKey.Margin = new Padding(1);
            pictureBoxKey.Name = "pictureBoxKey";
            pictureBoxKey.Size = new Size(30, 30);
            pictureBoxKey.TabIndex = 3;
            pictureBoxKey.TabStop = false;
            pictureBoxKey.Click += pictureBoxKey_Click;
            // 
            // buttonSetPipeline
            // 
            buttonSetPipeline.BackColor = SystemColors.ButtonHighlight;
            buttonSetPipeline.Font = new Font("Lucida Sans Typewriter", 10F);
            buttonSetPipeline.ForeColor = SystemColors.GrayText;
            buttonSetPipeline.Location = new Point(876, 24);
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
            buttonReset.BackColor = SystemColors.ButtonFace;
            buttonReset.Font = new Font("Lucida Sans Typewriter", 9.75F);
            buttonReset.ForeColor = SystemColors.GrayText;
            buttonReset.Location = new Point(873, 2);
            buttonReset.Margin = new Padding(1);
            buttonReset.Name = "buttonReset";
            buttonReset.Size = new Size(120, 27);
            buttonReset.TabIndex = 25;
            buttonReset.Text = "Reset Form";
            buttonReset.UseVisualStyleBackColor = false;
            // 
            // textBoxPipe
            // 
            textBoxPipe.BackColor = SystemColors.ControlLightLight;
            textBoxPipe.Font = new Font("Lucida Sans Typewriter", 10F);
            textBoxPipe.Location = new Point(256, 64);
            textBoxPipe.Margin = new Padding(1);
            textBoxPipe.MaxLength = 8192;
            textBoxPipe.Name = "textBoxPipe";
            textBoxPipe.ReadOnly = true;
            textBoxPipe.Size = new Size(615, 23);
            textBoxPipe.TabIndex = 16;
            // 
            // buttonEncrypt
            // 
            buttonEncrypt.BackColor = SystemColors.ButtonHighlight;
            buttonEncrypt.Font = new Font("Lucida Sans Typewriter", 9.75F);
            buttonEncrypt.ForeColor = SystemColors.GrayText;
            buttonEncrypt.Location = new Point(2, 4);
            buttonEncrypt.Margin = new Padding(1);
            buttonEncrypt.Name = "buttonEncrypt";
            buttonEncrypt.Size = new Size(122, 27);
            buttonEncrypt.TabIndex = 21;
            buttonEncrypt.Text = "Encrypt";
            buttonEncrypt.UseVisualStyleBackColor = false;
            // 
            // buttonDecrypt
            // 
            buttonDecrypt.BackColor = SystemColors.ButtonHighlight;
            buttonDecrypt.Font = new Font("Lucida Sans Typewriter", 9.75F);
            buttonDecrypt.ForeColor = SystemColors.GrayText;
            buttonDecrypt.Location = new Point(135, 4);
            buttonDecrypt.Margin = new Padding(1);
            buttonDecrypt.Name = "buttonDecrypt";
            buttonDecrypt.Size = new Size(120, 27);
            buttonDecrypt.TabIndex = 22;
            buttonDecrypt.Text = "Decrypt";
            buttonDecrypt.UseVisualStyleBackColor = false;
            // 
            // pictureBoxDelete
            // 
            pictureBoxDelete.BackColor = SystemColors.Control;
            pictureBoxDelete.Image = Properties.Resources.image_delete;
            pictureBoxDelete.Location = new Point(876, 62);
            pictureBoxDelete.Margin = new Padding(1);
            pictureBoxDelete.Name = "pictureBoxDelete";
            pictureBoxDelete.Size = new Size(27, 27);
            pictureBoxDelete.TabIndex = 17;
            pictureBoxDelete.TabStop = false;
            pictureBoxDelete.Click += pictureBoxDelete_Click;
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
            buttonHashPipe.BackColor = SystemColors.ButtonFace;
            buttonHashPipe.Font = new Font("Lucida Sans Typewriter", 10F);
            buttonHashPipe.ForeColor = SystemColors.GrayText;
            buttonHashPipe.Location = new Point(751, 24);
            buttonHashPipe.Margin = new Padding(1);
            buttonHashPipe.Name = "buttonHashPipe";
            buttonHashPipe.Size = new Size(120, 27);
            buttonHashPipe.TabIndex = 6;
            buttonHashPipe.Text = "Hash Pipe";
            buttonHashPipe.UseVisualStyleBackColor = false;
            buttonHashPipe.Click += Hash_Pipe_Click;
            // 
            // labelInfoMessage
            // 
            labelInfoMessage.BackColor = SystemColors.Info;
            labelInfoMessage.Font = new Font("Lucida Sans", 10F);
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
            statusStrip.Location = new Point(0, 703);
            statusStrip.Name = "statusStrip";
            statusStrip.Size = new Size(1004, 22);
            statusStrip.TabIndex = 44;
            statusStrip.Text = "statusStrip";
            // 
            // statusLabelSource
            // 
            statusLabelSource.AutoSize = false;
            statusLabelSource.Font = new Font("Lucida Sans Typewriter", 9F);
            statusLabelSource.Name = "statusLabelSource";
            statusLabelSource.Size = new Size(216, 17);
            statusLabelSource.Text = "statusLabelSource";
            // 
            // statusLabelMsg
            // 
            statusLabelMsg.AutoSize = false;
            statusLabelMsg.Font = new Font("Lucida Sans Typewriter", 9F);
            statusLabelMsg.Name = "statusLabelMsg";
            statusLabelMsg.Size = new Size(520, 17);
            statusLabelMsg.Text = "statusLabelMsg";
            // 
            // statusLabelDestination
            // 
            statusLabelDestination.AutoSize = false;
            statusLabelDestination.Font = new Font("Lucida Sans Typewriter", 9F);
            statusLabelDestination.Name = "statusLabelDestination";
            statusLabelDestination.Size = new Size(216, 17);
            statusLabelDestination.Text = "statusLabelDestination";
            // 
            // groupBoxFiles
            // 
            groupBoxFiles.AllowDrop = true;
            groupBoxFiles.BackColor = SystemColors.Control;
            groupBoxFiles.Font = new Font("Lucida Sans Typewriter", 8F);
            groupBoxFiles.Location = new Point(1, 97);
            groupBoxFiles.Margin = new Padding(1);
            groupBoxFiles.Name = "groupBoxFiles";
            groupBoxFiles.Padding = new Padding(1);
            groupBoxFiles.Size = new Size(1001, 156);
            groupBoxFiles.TabIndex = 18;
            groupBoxFiles.TabStop = false;
            groupBoxFiles.Text = "groupBoxFiles";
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
            panelButtonsMessage.Location = new Point(1, 256);
            panelButtonsMessage.Margin = new Padding(1);
            panelButtonsMessage.Name = "panelButtonsMessage";
            panelButtonsMessage.Padding = new Padding(1);
            panelButtonsMessage.Size = new Size(1001, 40);
            panelButtonsMessage.TabIndex = 20;
            // 
            // tabControlWithHexSrc
            // 
            tabControlWithHexSrc.BackColor = SystemColors.Control;
            tabControlWithHexSrc.Font = new Font("Lucida Sans Typewriter", 9F);
            tabControlWithHexSrc.Location = new Point(0, 300);
            tabControlWithHexSrc.Margin = new Padding(1);
            tabControlWithHexSrc.MaxLength = 1048576;
            tabControlWithHexSrc.Multiline = true;
            tabControlWithHexSrc.Name = "tabControlWithHexSrc";
            tabControlWithHexSrc.Size = new Size(500, 400);
            tabControlWithHexSrc.TabIndex = 40;
            // 
            // tabControlWithHexDest
            // 
            tabControlWithHexDest.BackColor = SystemColors.Control;
            tabControlWithHexDest.Font = new Font("Lucida Console", 9F, FontStyle.Regular, GraphicsUnit.Point, 0);
            tabControlWithHexDest.Location = new Point(502, 300);
            tabControlWithHexDest.Margin = new Padding(1);
            tabControlWithHexDest.MaxLength = 1048576;
            tabControlWithHexDest.Multiline = true;
            tabControlWithHexDest.Name = "tabControlWithHexDest";
            tabControlWithHexDest.Size = new Size(500, 400);
            tabControlWithHexDest.TabIndex = 46;
            // 
            // comboBoxCompression
            // 
            comboBoxCompression.BackColor = SystemColors.Control;
            comboBoxCompression.DropDownStyle = ComboBoxStyle.DropDownList;
            comboBoxCompression.Font = new Font("Lucida Sans Typewriter", 10F);
            comboBoxCompression.FormattingEnabled = true;
            comboBoxCompression.Items.AddRange(new object[] { "GZip" });
            comboBoxCompression.Location = new Point(8, 64);
            comboBoxCompression.Margin = new Padding(1);
            comboBoxCompression.MaxDropDownItems = 32;
            comboBoxCompression.Name = "comboBoxCompression";
            comboBoxCompression.Size = new Size(82, 23);
            comboBoxCompression.TabIndex = 13;
            // 
            // comboBoxEncoding
            // 
            comboBoxEncoding.BackColor = SystemColors.Control;
            comboBoxEncoding.DropDownStyle = ComboBoxStyle.DropDownList;
            comboBoxEncoding.DropDownWidth = 144;
            comboBoxEncoding.Font = new Font("Lucida Sans Typewriter", 10F);
            comboBoxEncoding.FormattingEnabled = true;
            comboBoxEncoding.Items.AddRange(new object[] { "Base64" });
            comboBoxEncoding.Location = new Point(905, 64);
            comboBoxEncoding.Margin = new Padding(1);
            comboBoxEncoding.MaxDropDownItems = 32;
            comboBoxEncoding.Name = "comboBoxEncoding";
            comboBoxEncoding.Size = new Size(91, 23);
            comboBoxEncoding.TabIndex = 19;
            // 
            // comboBoxAlgo
            // 
            comboBoxAlgo.BackColor = SystemColors.Control;
            comboBoxAlgo.DropDownStyle = ComboBoxStyle.DropDownList;
            comboBoxAlgo.DropDownWidth = 160;
            comboBoxAlgo.Font = new Font("Lucida Sans Typewriter", 10F);
            comboBoxAlgo.FormattingEnabled = true;
            comboBoxAlgo.Location = new Point(92, 64);
            comboBoxAlgo.Margin = new Padding(1);
            comboBoxAlgo.MaxDropDownItems = 32;
            comboBoxAlgo.Name = "comboBoxAlgo";
            comboBoxAlgo.Size = new Size(129, 23);
            comboBoxAlgo.TabIndex = 14;
            // 
            // pictureBoxAddAlgo
            // 
            pictureBoxAddAlgo.BackColor = SystemColors.ControlLight;
            pictureBoxAddAlgo.Image = Properties.Resources.AddAesArrowHover;
            pictureBoxAddAlgo.Location = new Point(222, 62);
            pictureBoxAddAlgo.Margin = new Padding(1);
            pictureBoxAddAlgo.Name = "pictureBoxAddAlgo";
            pictureBoxAddAlgo.Size = new Size(32, 27);
            pictureBoxAddAlgo.TabIndex = 15;
            pictureBoxAddAlgo.TabStop = false;
            pictureBoxAddAlgo.Click += pictureBoxAddAlgo_Click;
            // 
            // comboBoxCipherModes
            // 
            comboBoxCipherModes.BackColor = SystemColors.Control;
            comboBoxCipherModes.DropDownStyle = ComboBoxStyle.DropDownList;
            comboBoxCipherModes.DropDownWidth = 144;
            comboBoxCipherModes.Font = new Font("Lucida Sans Typewriter", 10F);
            comboBoxCipherModes.FormattingEnabled = true;
            comboBoxCipherModes.Items.AddRange(new object[] { "Base64" });
            comboBoxCipherModes.Location = new Point(639, 27);
            comboBoxCipherModes.Margin = new Padding(1);
            comboBoxCipherModes.MaxDropDownItems = 32;
            comboBoxCipherModes.Name = "comboBoxCipherModes";
            comboBoxCipherModes.Size = new Size(104, 23);
            comboBoxCipherModes.TabIndex = 47;
            // 
            // EncryptFormSimple
            // 
            AutoScaleDimensions = new SizeF(7F, 16F);
            AutoScaleMode = AutoScaleMode.Font;
            BackColor = SystemColors.Control;
            ClientSize = new Size(1004, 725);
            Controls.Add(comboBoxCipherModes);
            Controls.Add(comboBoxAlgo);
            Controls.Add(pictureBoxAddAlgo);
            Controls.Add(comboBoxEncoding);
            Controls.Add(comboBoxCompression);
            Controls.Add(tabControlWithHexDest);
            Controls.Add(tabControlWithHexSrc);
            Controls.Add(pictureBoxDelete);
            Controls.Add(textBoxPipe);
            Controls.Add(panelButtonsMessage);
            Controls.Add(groupBoxFiles);
            Controls.Add(statusStrip);
            Controls.Add(buttonHashPipe);
            Controls.Add(buttonSetPipeline);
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
            Name = "EncryptFormSimple";
            Text = "EncryptFormSimple";
            FormClosed += menuFileExit_Close;
            menuStripEncrypt.ResumeLayout(false);
            menuStripEncrypt.PerformLayout();
            ((System.ComponentModel.ISupportInitialize)enumOptionsBindingSource).EndInit();
            ((System.ComponentModel.ISupportInitialize)pictureBoxKey).EndInit();
            ((System.ComponentModel.ISupportInitialize)pictureBoxDelete).EndInit();
            statusStrip.ResumeLayout(false);
            statusStrip.PerformLayout();
            panelButtonsMessage.ResumeLayout(false);
            ((System.ComponentModel.ISupportInitialize)pictureBoxAddAlgo).EndInit();
            ResumeLayout(false);
            PerformLayout();
        }

        #endregion
        private BindingSource enumOptionsBindingSource;
        protected internal PictureBox pictureBoxKey;
        protected internal Button buttonSetPipeline;
        protected internal Button buttonHashPipe;
        protected internal MenuStrip menuStripEncrypt;
        protected internal ToolStripMenuItem toolMenuMain;
        protected internal ToolStripMenuItem menuFileOpen;
        protected internal ToolStripMenuItem menuMainDecrypt;
        protected internal ToolStripSeparator toolStripSeparator1;
        protected internal ToolStripMenuItem menuFileExit;
        protected internal Button buttonReset;
        protected internal TextBox textBoxPipe;
        protected internal ToolStripMenuItem menuMainSave;
        protected internal ToolStripSeparator toolStripSeparator2;
        protected internal ToolStripMenuItem menuMainEncrypt;
        protected internal ToolStripMenuItem menuMainReset;
        protected internal ToolStripMenuItem menuMainRandomText;
        protected internal ToolStripMenuItem menuMainSetPipe;
        protected internal ToolStripSeparator toolStripSeparator3;
        protected internal Button buttonEncrypt;
        protected internal Button buttonDecrypt;
        protected internal PictureBox pictureBoxDelete;
        protected internal Button buttonRandomText;
        internal  ToolStripMenuItem menuMainHashPipe;
        internal  ToolStripMenuItem menuHelp;
        internal  ToolStripMenuItem menuAbout;
        internal  ToolStripMenuItem menuHelpHelp;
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
        private ToolStripMenuItem menuOptionsMenuFileSettings;
        private ToolStripMenuItem menuItemCreatePipeSettingsFromFileName;
        private ToolStripMenuItem menuFileSettingsItemAutomaticallySaveToTemp;
        private Controls.GroupBoxFiles groupBoxFiles;
        private Panel panelButtonsMessage;
        private TextBox tabControlWithHexSrc;
        private TextBox tabControlWithHexDest;
        internal ToolStripMenuItem menuOptionsMenuWindowsCharHexDecOctBin;
        internal ToolStripMenuItem menuOptionsMenuWindowsitemAbout;
        protected internal ToolStripMenuItem menuMainDownloadImage;
        internal ToolStripMenuItem menuHelpUrlFetch;
        protected internal ComboBox comboBoxCompression;        
        protected internal ComboBox comboBoxEncoding;
        protected internal ComboBox comboBoxAlgo;
        protected internal PictureBox pictureBoxAddAlgo;
        protected internal ComboBox comboBoxCipherModes;
        private ToolStripMenuItem menuForms;
        protected internal ToolStripMenuItem menuMainItemSimple;
        protected internal ToolStripMenuItem menuMainComplex;
        private ToolStripMenuItem menuMainZenMatrix;
        protected internal ToolStripMenuItem menuMainItemOneTwoThreeFish;
        private ToolStripMenuItem menuOptionsMenuVisualModes;
        private ToolStripMenuItem menuVisualModesItemClassic;
        private ToolStripMenuItem menuVisualModesItemDark;
        private ToolStripMenuItem menuVisualModesItemSystem;
        private ToolStripMenuItem cipherModeToolStripMenuItem;
        private ToolStripMenuItem menuCipherModeItemCBC;
        private ToolStripMenuItem menuCipherModeItemCCM;
        private ToolStripMenuItem menuCipherModeItemCFB;
        private ToolStripMenuItem menuCipherModeItemCTS;
        private ToolStripMenuItem menuCipherModeItemEAX;
        private ToolStripMenuItem menuCipherModeItemECB;
        private ToolStripMenuItem menuCipherModeItemGOFB;
        private ToolStripMenuItem menuOptionsItemsWarnings;
        private ToolStripMenuItem warnOnDoubleZippingToolStripMenuItem;
        private ToolStripMenuItem warnOnEmptyPipeToolStripMenuItem;
        private ToolStripMenuItem menuFileSettingsItemSaveSettingsToJson;
        private ToolStripMenuItem menuItemIncludeCiphers;
        private ToolStripMenuItem menuItemIncludeBlockCiphers;
        private ToolStripMenuItem menuItemIncludeStreamCiphers;
        private ToolStripMenuItem menuItemIncludeAeadCiphers;
        private ToolStripMenuItem menuItemIncludeWrapCiphers;        
    }


}