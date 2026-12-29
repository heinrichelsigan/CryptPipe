using EU.CqrXs.Crypt.Cipher.Block;
using EU.CqrXs.Gui.Properties;
using EU.CqrXs.Util;

namespace EU.CqrXs.Gui.Forms
{

    /// <summary>
    /// ZenMatrix Form for displaying and managing permutation keys of <see cref="ZenMatrix"/>
    /// </summary>
    public partial class ZenMatrixForm : EncryptFormBase
    {
        public ZenMatrixForm()
        {
            InitializeComponent();

            menuVisualModesItemClassic.Click += menuVisualMode_Change;
            menuVisualModesItemDark.Click += menuVisualMode_Change;
            menuVisualModesItemSystem.Click += menuVisualMode_Change;

            menuOptionsModesComplex.Click += menuMainComplex_Click;
            menuOptionsModesSimple.Click += menuMainFormSimple_Click;
            menuOptionsModes123Fish.Click += menuMainFormOneTwoThreeFish_Click;
            menuOptionsModesAeadCipher.Click += menuMainFormAeadCipher_Click;

            menuVisualModesItemClassic.Enabled = (Program.ColorMode != SystemColorMode.Classic);
            menuVisualModesItemSystem.Enabled = (Program.ColorMode != SystemColorMode.System);
            menuVisualModesItemDark.Enabled = (Program.ColorMode != SystemColorMode.Dark);
        }

        #region menu about help exit click

        
        private void menuAbout_Click_1(object sender, EventArgs e)
        {
            AboutDialog aboutDialog = new AboutDialog();
            aboutDialog.ShowDialog();
        }

        private void menuHelpHelp_Click(object sender, EventArgs e)
        {
            // System.Windows.Forms.Help.ShowHelp(this, Resources.HelpUrl);
            System.Windows.Forms.Help.ShowHelp(this, Resources.HelpUrl, HelpNavigator.TableOfContents, "cqrxs.eu");
        }

        private void exitToolStripMenuItem_Click(object sender, EventArgs e)
        {
            Application.Exit();
        }

        #endregion menu about help exit click

    }
}
