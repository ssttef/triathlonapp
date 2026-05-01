using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using TriathlonApp.Model;

namespace TriathlonApp.Repository
{
    public class InMemoryParticipantRepository
    {
        private List<Participant> _participants = new List<Participant>();
        public InMemoryParticipantRepository()
        {
            _participants.Add(new Participant { Id = 1, Name = "Arthur Spilescu" });
            _participants.Add(new Participant { Id = 2, Name = "Mara Mihai" });
            _participants.Add(new Participant { Id = 3, Name = "Eve Vadescu" });
        }
        public List<Participant> GetAll() => _participants;
        public void Add(Participant p )
        {
            p.Id = _participants.Count > 0 ? _participants.Max(x => x.Id) + 1 : 1;
            _participants.Add(p);
        }
    }
}
