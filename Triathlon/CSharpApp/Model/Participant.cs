using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace TriathlonApp.Model
{
    public class Participant
    {
        public int Id { get; set; }
        public string Name { get; set; }


        public override string ToString() => Name; 
    }
}
