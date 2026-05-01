using TriathlonApp.Networking;
using TriathlonApp.Service;

namespace Triathlon
{
    internal static class Program
    {
        /// <summary>
        ///  The main entry point for the application.
        /// </summary>
        [STAThread]
        static void Main()
        {
            Application.EnableVisualStyles();
            Application.SetCompatibleTextRenderingDefault(false);
            ServerProxy proxy = new ServerProxy("127.0.0.1", 55555);
            proxy.Connect();
            TriathlonService service = new TriathlonService(proxy);

            Application.Run(new Login(service));
        }
    }
}