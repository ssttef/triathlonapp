using System;
using System.Collections.Generic;
using System.Linq;
using Newtonsoft.Json; 
using TriathlonApp.Model;
using TriathlonApp.Networking;

namespace TriathlonApp.Service
{
    public class TriathlonService
    {
        private ServerProxy _proxy;
        public ServerProxy Proxy => _proxy;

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
            string jsonResponse = _proxy.GetParticipantsJson();
            if (string.IsNullOrEmpty(jsonResponse)) return new List<Participant>();

            return JsonConvert.DeserializeObject<List<Participant>>(jsonResponse);
        }
    }
}