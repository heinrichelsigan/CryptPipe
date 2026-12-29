using EU.CqrXs.Crypt.Cipher;
using EU.CqrXs.Crypt.EnDeCoding;
using System;
using System.Collections.Generic;
using System.Net;
using System.Net.Http;
using System.Text;
using System.Threading.Tasks;

namespace EU.CqrXs.Net.WebHttp
{


    /// <summary>
    /// HttpClientRequest encapsulation
    /// </summary>
    public static class HttpClientRequest
    {

        private static HttpClient httpClientR;
        public static HttpClient HttpClientR { get => httpClientR; }


        static HttpClientRequest()
        {
        }

        public static HttpClient GetHttpClient(string baseAddr, string secretKey, string hostName = "area23.at", System.Text.Encoding encoding = null)
        {
            encoding = encoding ?? Encoding.UTF8;

            httpClientR = new HttpClient();
            httpClientR.BaseAddress = new Uri(baseAddr);
            httpClientR.DefaultRequestHeaders.Add("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
            httpClientR.DefaultRequestHeaders.Add("AcceptLanguage", "en-US");
            httpClientR.DefaultRequestHeaders.Add("Host", hostName);
            httpClientR.DefaultRequestHeaders.Add("UserAgent", "C# 11.0");


            return httpClientR;
        }


        public static HttpClient GetHttpClient(string baseAddr, string hostName = "area23.at", System.Text.Encoding encoding = null)
        {
            encoding = encoding ?? Encoding.UTF8;

            httpClientR = new HttpClient();
            httpClientR.BaseAddress = new Uri(baseAddr);
            httpClientR.DefaultRequestHeaders.Add("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
            httpClientR.DefaultRequestHeaders.Add("AcceptLanguage", "en-US");
            httpClientR.DefaultRequestHeaders.Add("Host", hostName);
            httpClientR.DefaultRequestHeaders.Add("UserAgent", "C# 11.0");

            return httpClientR;
        }

        public static IDictionary<string, string> GetHeaders(string hostName = "area23.at")
        {
            IDictionary<string, string> dict = new Dictionary<string, string>();
            dict.Add("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
            dict.Add("AcceptLanguage", "en-US");
            dict.Add("Host", hostName);
            dict.Add("UserAgent", "C# 11.0");

            return dict;
        }


        public async static Task<HttpResponseMessage> GetClientIpByUrl(string url)
        {
            Uri uri = new Uri(url);
            httpClientR = HttpClientRequest.GetHttpClient(url, "area23.at",  Encoding.UTF8);
            return await httpClientR.GetAsync(uri);
        }

        public static bool PostCqrMsg(string url, string msg)
        {
            Uri uri = new Uri(url);
            httpClientR = HttpClientRequest.GetHttpClient(url, "locahost", Encoding.UTF8);

            HttpRequestMessage req = new HttpRequestMessage(HttpMethod.Post, uri);
            req.RequestUri = uri;
            req.Content = new StringContent(msg);

            var task = Task.Run(async () => await httpClientR.SendAsync(req));
            var result = task.Wait(100);
            HttpResponseMessage res = task.Result;
            
            return res.IsSuccessStatusCode;
        }


        public static async Task<HttpResponseMessage> GetClientBodyFromArea23(bool area23 = false, string urlR = "https://cqrxs.eu/net/R.aspx")
        {
            string url = (area23) ? "https://area23.at/net/R.aspx" : urlR;
            return await GetClientIpByUrl(url);
        }


        public static IPAddress GetClientIP(string urlR = "https://area23.at/net/R.aspx")
        {
            string myIp = GetClientBodyFromArea23(true).Result.ToString();
            if (myIp.Contains("<body>"))
            {
                myIp = myIp.Substring(myIp.IndexOf("<body>"));
                if (myIp.Contains("</body>"))
                    myIp = myIp.Substring(0, myIp.IndexOf("</body>")).Replace("<body>", "").Replace("</body>", "");
            }
            IPAddress ipClient = IPAddress.Parse(myIp);
            

            return ipClient;
        }




    }

}
