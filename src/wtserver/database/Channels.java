/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package wtserver.database;

import java.util.ArrayList;
import java.util.StringTokenizer;

/**
 *
 * @author MSI
 */
public class Channels extends DatabaseConnection {
    
    // private String weburl; // Not used in mock
    
    public Channels()
    {
        // weburl = webserver + "channels.php";
    }
    
    public class Channel {
        private String channelName;
        private short channelPort;
        public Channel(String channelName, short channelPort)
        {
            this.channelName = channelName;
            this.channelPort = channelPort;
        }
        
        public String getChannelName()
        {
            return channelName;
        }
        
        public short getChannelPort()
        {
            return channelPort;
        }
    }
    
    public ArrayList<Channel> getChannels()
    {
        ArrayList<Channel> channels = new ArrayList<Channel>();
        
        // Mock channel
        channels.add(new Channel("WolfTeam Server 1", (short) 40707));
        
        return channels;
    }
}
