import java.util.*;

/**
 * SMART METRO NAVIGATOR - Pro Edition
 * Features: Multi-line support, Fast-path (Dijkstra), and Maintenance/Blocked Station logic.
 */
public class MetroNavigator {
    public static void main(String[] args) {
        MetroSystem metro = new MetroSystem();

        // 1. Setup the Metro Network (Example: Delhi Metro Blue & Yellow Lines)
        // YELLOW LINE
        metro.addTrack("Samaypur Badli", "Azadpur", 12, "Yellow");
        metro.addTrack("Azadpur", "Kashmere Gate", 15, "Yellow");
        metro.addTrack("Kashmere Gate", "Rajiv Chowk", 10, "Yellow");
        metro.addTrack("Rajiv Chowk", "Hauz Khas", 18, "Yellow");
        metro.addTrack("Hauz Khas", "HUDA City Centre", 25, "Yellow");

        // BLUE LINE
        metro.addTrack("Dwarka Sector 21", "Rajouri Garden", 20, "Blue");
        metro.addTrack("Rajouri Garden", "Rajiv Chowk", 15, "Blue");
        metro.addTrack("Rajiv Chowk", "Laxmi Nagar", 12, "Blue");
        metro.addTrack("Laxmi Nagar", "Vaishali", 10, "Blue");
        metro.addTrack("Laxmi Nagar", "Noida City Centre", 15, "Blue");

        // INTERCHANGE (Sample Magenta Line link)
        metro.addTrack("Hauz Khas", "Botanical Garden", 20, "Magenta");
        metro.addTrack("Botanical Garden", "Noida City Centre", 5, "Blue");

        // 2. Interactive UI
        Scanner scanner = new Scanner(System.in);
        System.out.println("==============================================");
        System.out.println("          SMART METRO ROUTE NAVIGATOR         ");
        System.out.println("==============================================");
        
        System.out.print("Any station under maintenance? (Enter name or 'None'): ");
        String blocked = scanner.nextLine().trim();
        if (!blocked.equalsIgnoreCase("None")) {
            metro.setMaintenance(blocked, true);
        }

        System.out.println("\nAvailable Stations: " + metro.stations.keySet());
        System.out.println("----------------------------------------------");

        try {
            System.out.print("Enter Start Station: ");
            String start = scanner.nextLine().trim();

            System.out.print("Enter Destination: ");
            String end = scanner.nextLine().trim();

            metro.findFastestRoute(start, end);
        } catch (Exception e) {
            System.out.println("Error: Invalid Input.");
        } finally {
            scanner.close();
        }
    }
}

class Connection {
    String target;
    int time;
    String line;

    public Connection(String target, int time, String line) {
        this.target = target;
        this.time = time;
        this.line = line;
    }
}

class Station implements Comparable<Station> {
    String name;
    List<Connection> connections = new ArrayList<>();
    boolean isBlocked = false;
    
    int minTime = Integer.MAX_VALUE;
    Station parent = null;
    String arrivalLine = "";

    public Station(String name) {
        this.name = name;
    }

    @Override
    public int compareTo(Station other) {
        return Integer.compare(this.minTime, other.minTime);
    }
}

class MetroSystem {
    Map<String, Station> stations = new HashMap<>();

    public void addStation(String name) {
        stations.putIfAbsent(name, new Station(name));
    }

    public void addTrack(String s1, String s2, int time, String line) {
        addStation(s1);
        addStation(s2);
        stations.get(s1).connections.add(new Connection(s2, time, line));
        stations.get(s2).connections.add(new Connection(s1, time, line));
    }

    public void setMaintenance(String name, boolean status) {
        if (stations.containsKey(name)) {
            stations.get(name).isBlocked = status;
            System.out.println(">>> SYSTEM UPDATE: " + name + " is CLOSED for maintenance.");
        }
    }

    public void findFastestRoute(String startName, String endName) {
        if (!stations.containsKey(startName) || !stations.containsKey(endName)) {
            System.out.println("Error: Station not found.");
            return;
        }

        // Reset
        for (Station s : stations.values()) {
            s.minTime = Integer.MAX_VALUE;
            s.parent = null;
        }

        Station start = stations.get(startName);
        if(start.isBlocked) {
            System.out.println("Cannot start from a blocked station.");
            return;
        }
        
        start.minTime = 0;
        PriorityQueue<Station> pq = new PriorityQueue<>();
        pq.add(start);

        while (!pq.isEmpty()) {
            Station current = pq.poll();

            if (current.name.equals(endName)) break;

            for (Connection conn : current.connections) {
                Station neighbor = stations.get(conn.target);

                if (neighbor.isBlocked) continue;

                int timeWeight = current.minTime + conn.time;
                
                // Extra logic: Add 5 mins penalty for line change
                if (current.parent != null && !conn.line.equals(current.arrivalLine)) {
                    timeWeight += 5; 
                }

                if (timeWeight < neighbor.minTime) {
                    neighbor.minTime = timeWeight;
                    neighbor.parent = current;
                    neighbor.arrivalLine = conn.line;
                    pq.add(neighbor);
                }
            }
        }

        displayPath(endName);
    }

    private void displayPath(String endName) {
        Station endNode = stations.get(endName);
        if (endNode.minTime == Integer.MAX_VALUE) {
            System.out.println("No route available (Stations might be blocked).");
        } else {
            System.out.println("\n--- OPTIMIZED METRO ROUTE ---");
            System.out.println("Estimated Travel Time: " + endNode.minTime + " mins");
            
            List<String> path = new ArrayList<>();
            Station at = endNode;
            while (at != null) {
                path.add(at.name + (at.parent != null ? " [" + at.arrivalLine + " Line]" : ""));
                at = at.parent;
            }
            Collections.reverse(path);
            
            for (int i = 0; i < path.size(); i++) {
                System.out.print(path.get(i) + (i == path.size() - 1 ? "" : " -> \n"));
            }
            System.out.println("\n-----------------------------");
        }
    }
}