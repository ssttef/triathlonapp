using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;
using TriathlonApp.Model;
using TriathlonApp.Service;

namespace TriathlonApp
{
    public partial class MainForm : Form
    {
        private TriathlonService _service;

        public MainForm(TriathlonService service, string username)
        {
            InitializeComponent();
            this._service = service;
            this._service.Proxy.DataUpdated += HandleServerUpdate;

            LoadData();
        }
        private void HandleServerUpdate()
        {
            if (this.InvokeRequired)
            {
                this.BeginInvoke(new Action(HandleServerUpdate));
                return;
            }

            LoadData(shouldSort: true);
        }

        private void LoadData(bool shouldSort = false)
        {
            var data = _service.GetParticipants();
            if (data != null)
            {
                dvgParticipants.DataSource = null;

                if (shouldSort)
                {
                    dvgParticipants.DataSource = data.OrderBy(p => p.Name).ToList();
                }
                else
                {
                    dvgParticipants.DataSource = data; 
                }
            }
        }

        private void button1_Click(object sender, EventArgs e)
        {
            _service.Proxy.SendUpdateEvent();
        }

        private void btnLogout_Click(object sender, EventArgs e)
        {
            this._service.Proxy.DataUpdated -= HandleServerUpdate;
            this.Close();
        }

        private void label1_Click(object sender, EventArgs e) { }
    }
}