using System;
using System.Net.Sockets;
using System.IO;
using System.Threading.Tasks;
using System.Threading;

namespace TriathlonApp.Networking
{
    public delegate void UpdateDelegate();

    public class ServerProxy
    {
        private string _host;
        private int _port;
        private TcpClient _connection;
        private NetworkStream _stream;
        private StreamReader _reader;
        private StreamWriter _writer;

        public event UpdateDelegate DataUpdated;

        public ServerProxy(string host, int port)
        {
            _host = host;
            _port = port;
        }

        public void Connect()
        {
            try
            {
                _connection = new TcpClient(_host, _port);
                _stream = _connection.GetStream();
                _writer = new StreamWriter(_stream) { AutoFlush = true };
                _reader = new StreamReader(_stream);
                Console.WriteLine("Conectat la serverul Java!");

                StartReaderThread();
            }
            catch (Exception e)
            {
                Console.WriteLine("Nu s-a putut conecta: " + e.Message);
            }
        }

        private void StartReaderThread()
        {
            Task.Run(() =>
            {
                try
                {
                    while (true)
                    {
                        string response = _reader.ReadLine();
                        if (response == null) break;

                        if (response == "REFRESH_REQUIRED")
                        {
                            Console.WriteLine("[PROXY] Notificare primită: Se cere refresh!");
                            DataUpdated?.Invoke();
                        }
                        else
                        {
                            
                            _lastResponse = response;
                            _responseReceived.Set(); 
                        }
                    }
                }
                catch (Exception e)
                {
                    Console.WriteLine("Eroare la citire: " + e.Message);
                }
            });
        }

        private string _lastResponse;
        private AutoResetEvent _responseReceived = new AutoResetEvent(false);

        public bool SendLogin(string username, string password)
        {
            _writer.WriteLine("LOGIN:" + username + ":" + password);
            _responseReceived.WaitOne(); 
            return _lastResponse != null && (_lastResponse.Contains("OK") || _lastResponse.Contains("true"));
        }

        public string GetParticipantsJson()
        {
            _writer.WriteLine("GET_PARTICIPANTS");
            _responseReceived.WaitOne(); 
            return _lastResponse;
        }

        public void SendUpdateEvent()
        {
            _writer.WriteLine("UPDATE_DATA");
        }
    }
}