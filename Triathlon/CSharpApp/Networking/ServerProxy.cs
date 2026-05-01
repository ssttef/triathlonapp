using System;
using System.Net.Sockets;
using System.IO;

namespace TriathlonApp.Networking
{
    public class ServerProxy
    {
        private string _host;
        private int _port;
        private TcpClient _connection;
        private NetworkStream _stream;
        private StreamReader _reader;
        private StreamWriter _writer;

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
            }
            catch (Exception e)
            {
                Console.WriteLine("Nu s-a putut conecta: " + e.Message);
            }
        }

        public bool SendLogin(string username, string password)
        {
            string jsonRequest = "{\"type\":\"LOGIN\", \"data\":\"" + username + ":" + password + "\"}";
            _writer.WriteLine(jsonRequest);

            string response = _reader.ReadLine();
            Console.WriteLine("Răspuns server: " + response);

            return response != null && response.Contains("OK");
        }
    }
}