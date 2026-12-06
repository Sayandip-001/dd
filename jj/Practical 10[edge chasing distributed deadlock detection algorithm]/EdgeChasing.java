public class EdgeChasing {

static int[][] wait = {

{10,1,0}, //PO waits for PI

{10, 0, 1}, //Pl waits for P2

{1,0,0} //P2 waits for PO
};

static boolean elfse(int start, int current, boolean[] seen) {

for (int next = 0; next < 3; next++) {

if (wait[current] [next] == 1)
     { System.out.println("Probe: P" + start +
                "->P" + current + " -> P" + next);

if (next== start) return true;

if (!seen[next]) {

seen[next] true;

if (chase(start, next, seen)) return true;
}
     }
}

return false;
}

public static void main(String[] args) {

boolean[] seen new boolean[3];

seen[0] = true;

if (chase(0, 0, seen))

System.out.println("Deadlock detected: cycle found");

else

System.out.println("No deadlock detected");
}
}
