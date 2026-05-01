using System;
using System.Windows.Forms;
using TriathlonApp.Service;
using TriathlonApp.Networking;
using TriathlonApp; 

namespace Triathlon
{
    public partial class Login : Form
    {
        private TriathlonService _service;

        public Login(TriathlonService service)
        {
            InitializeComponent();
            this._service = service;
        }

        private void btnLogin_Click(object sender, EventArgs e)
        {
            string user = txtUsername.Text;
            string pass = txtPassword.Text;

            if (_service.Login(user, pass))
            {
                MainForm main = new MainForm(_service, user);
                main.Show();
                this.Hide();
            }
            else
            {
                MessageBox.Show("Username or password wrong!", "Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        private void label1_Click(object sender, EventArgs e)
        {
        }
    }
}