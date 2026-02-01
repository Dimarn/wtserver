/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package wtserver.database;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

/**
 *
 * @author MSI
 */
public class Users extends DatabaseConnection {

    // Mock Data Store
    private static Map<String, Integer> userIds = new HashMap<>();
    private static Map<Integer, UserInfo> userInfos = new HashMap<>();
    private static Map<Integer, ArrayList<Item>> userItems = new HashMap<>();
    private static Map<Integer, int[]> userEquips = new HashMap<>();
    private static int nextId = 1;

    public Users()
    {
        // No weburl needed
    }

    public int getLogin(String user, String password)
    {
        // Mock login: create user if not exists
        if (!userIds.containsKey(user)) {
            int newId = nextId++;
            userIds.put(user, newId);
            // Default user info
            userInfos.put(newId, new UserInfo(user, 1, 1000, 1000, 0, 0, 0, 0));
            // Default equips
            userEquips.put(newId, new int[30]);
            // Default items
            userItems.put(newId, new ArrayList<Item>());
        }

        return userIds.get(user);
    }

    public static class UserInfo {

        public String callsign;
        public int level, gp, gold, wc, cash, kill, death;

        public UserInfo(String callsign, int level, int gp, int gold, int wc, int cash, int kill, int death) {
            this.callsign = callsign;
            this.level = level;
            this.gp = gp;
            this.gold = gold;
            this.wc = wc;
            this.cash = cash;
            this.kill = kill;
            this.death = death;
        }
    }

    public UserInfo getUserInfo(int user_id)
    {
        return userInfos.get(user_id);
    }

    public static class Item {
        public int id;
        public int type;
        public int upgrade;
        public String expiry;

        public Item(int id, int type, int upgrade, String expiry) {
            this.id = id;
            this.type = type;
            this.upgrade = upgrade;
            this.expiry = expiry;
        }
    }
    public ArrayList<Item> getItems(int user_id)
    {
        ArrayList<Item> items = userItems.get(user_id);
        if (items == null) {
            items = new ArrayList<>();
        }
        return items;
    }

    public void addItems(int user_id, int item_id)
    {
        ArrayList<Item> items = getItems(user_id);
        // Dummy implementation: adding item with id = size + 1
        items.add(new Item(items.size() + 1, item_id, 0, "2099-12-31"));
        userItems.put(user_id, items);
    }

    public void setEquip(String field, int value, int user_id)
    {
        // Implementation depends on what 'field' maps to.
        // Since we don't know the mapping from string "field" to index, we might skip this or try to guess.
        // Assuming field is an index for now or just ignoring it as it's a mock.
        // If the client sends "0", "1", etc. as field.
        try {
            int index = Integer.parseInt(field);
            int[] equips = getEquipList(user_id);
            if (index >= 0 && index < equips.length) {
                equips[index] = value;
            }
        } catch (NumberFormatException e) {
            System.out.println("Unknown equip field: " + field);
        }
    }

    public int [] getEquipList(int user_id)
    {
        int[] equips = userEquips.get(user_id);
        if (equips == null) {
            equips = new int[30];
            userEquips.put(user_id, equips);
        }
        return equips;
    }

    public void registerKill(int killer_id, int dead_id) {
        UserInfo killer = getUserInfo(killer_id);
        if (killer != null) killer.kill++;

        UserInfo dead = getUserInfo(dead_id);
        if (dead != null) dead.death++;
    }

    public UserInfo addPoints(int user_id, int gold, int gp)
    {
        UserInfo user = getUserInfo(user_id);
        if (user != null) {
            user.gold += gold;
            user.gp += gp;
        }
        return user;
    }
}
