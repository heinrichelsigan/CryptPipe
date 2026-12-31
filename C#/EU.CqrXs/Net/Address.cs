using EU.CqrXs.Net.NameService;
using EU.CqrXs.Net.WebHttp;
using EU.CqrXs.Util;
using System.Net;
using System.Net.NetworkInformation;
using System.Net.Sockets;

namespace EU.CqrXs.Net
{
    public class Address
    {

        /// <summary>
        /// GetMacAddress returns Mac Address
        /// </summary>
        /// <returns><see cref="List{PhysicalAddress}"/></returns>
        public static List<PhysicalAddress> GetMacAddress()
        {
            List<PhysicalAddress> macList = new List<PhysicalAddress>();
            foreach (NetworkInterface nif in NetworkInterface.GetAllNetworkInterfaces())
            {
                if (nif.OperationalStatus == OperationalStatus.Up)
                    macList.Add(nif.GetPhysicalAddress());
            }

            return macList;
        }


        public static async Task<List<PhysicalAddress>> GetMacAddressAsync()
            => await Task<List<PhysicalAddress>>.Run<List<PhysicalAddress>>(
                () => (GetMacAddress()));

        /// <summary>
        /// GetIpAddresses gets all IPAddresses except loopback adapter
        /// </summary>
        /// <returns><see cref="List{IPAddressT}"/></returns>
        public static List<System.Net.IPAddress> GetIpAddresses()
        {
            HashSet<System.Net.IPAddress> ipAddrsHash = new HashSet<System.Net.IPAddress>();
            foreach (NetworkInterface nif in NetworkInterface.GetAllNetworkInterfaces())
            {
                foreach (var uniCastAddr in (nif.GetIPProperties().UnicastAddresses))
                {
                    if (uniCastAddr.Address.AddressFamily == AddressFamily.InterNetwork ||
                        uniCastAddr.Address.AddressFamily == AddressFamily.InterNetworkV6)
                    {
                        ipAddrsHash.Add(uniCastAddr.Address);
                    }
                }
            }

            return ipAddrsHash.ToList();
        }

        public static async Task<List<IPAddress>> GetIpAddressesAsync()
            => await Task<List<IPAddress>>.Run<List<IPAddress>>(
                () => (GetIpAddresses()));


        /// <summary>
        /// GetConnectedIpAddresses gets connected IPAddress list.
        /// </summary>
        /// <returns><see cref="List{IPAddress}"/></returns>
        public static string GetConnectedIpAddressHostName()
        {
            Task<string> task = Task<string>.Run<string>(async () => await GetConnectedIpAddressHostNameAsync());
            return task.Result;
        }


        /// <summary>
        /// GetConnectedIpAddressesAsync
        /// </summary>
        /// <returns><see cref="T:Task{List{IPAddress}}"/></returns>
        public static async Task<string> GetConnectedIpAddressHostNameAsync()
        {
            List<IPAddress> clientIPaddrs = new List<IPAddress>();
            List<IPAddress> serverIps = new List<IPAddress>();
            List<IPAddress> srvIps = new List<IPAddress>();

            try
            {
                srvIps = await DnsHelper.GetIpAddrsByHostNameAsync(
                                    EU.CqrXs.Util.Constants.PARISIENNE_AREA23_AT);
                serverIps.AddRange(srvIps);
            }
            catch (Exception exV6)
            {
                Area23Log.LogOriginMsgEx("NetworkAddresses", "GetConnectedIpAddresses(...) throwed Exception " + exV6.GetType(), exV6);
            }

            srvIps = await DnsHelper.GetIpAddrsByHostNameAsync(
                                    EU.CqrXs.Util.Constants.CQRXS_EU);
            foreach (IPAddress serverIp in srvIps)
                if (!serverIps.Contains(serverIp))
                    serverIps.Add(serverIp);

            srvIps = await DnsHelper.GetIpAddrsByHostNameAsync(
                                                EU.CqrXs.Util.Constants.AREA23_AT);
            foreach (IPAddress serverIp in srvIps)
                if (!serverIps.Contains(serverIp))
                    serverIps.Add(serverIp);

            foreach (IPAddress serverIp in serverIps)
            {
                string resp = string.Empty;
                IPAddress cIp;
                try
                {
                    cIp = WebClientRequest.ExternalClientIpFromServer("https://cqrxs.eu/net/R.aspx", System.Text.Encoding.UTF8);
                    // resp = (string) await TcpClientWebRequest.MakeWebRequestAsync(serverIp);
                    // cIp = IPAddress.Parse(resp);
                    if (!clientIPaddrs.Contains(cIp))
                    {
                        clientIPaddrs.Add(cIp);
                        IPHostEntry host = await Dns.GetHostEntryAsync(cIp);
                        if (host != null && !string.IsNullOrEmpty(host.HostName))
                            return host.HostName;
                    }
                }
                catch (Exception ex)
                {
                    Area23Log.LogOriginMsgEx("NetworkAddresses", "GetConnectedIpAddresses(...) throwed Exception " + ex.GetType(), ex);
                }
            }

            return (clientIPaddrs != null && clientIPaddrs.Count > 0) ?
                clientIPaddrs.ElementAt(0).ToString() : null;
        }


    }
}
