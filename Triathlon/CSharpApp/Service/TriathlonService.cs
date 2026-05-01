using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using TriathlonApp.Model;
using TriathlonApp.Networking;

namespace TriathlonApp.Service
{
    public class TriathlonService
    {
        private ServerProxy _proxy;

        public TriathlonService(ServerProxy proxy)
        {
            this._proxy = proxy;
        }

        public bool Login(string user, string pass)
        {
            return _proxy.SendLogin(user, pass);
        }

        public List<Participant> GetParticipants()
        {
            return new List<Participant>();
        }
    }
}