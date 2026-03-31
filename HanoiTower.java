// Hanoi Tower
// Move n disks from source peg to destination peg using auxiliary peg.
// Rules: only one disk at a time, no larger disk on top of smaller disk.
public class HanoiTower {

    private static int moveCount = 0;

    // Recursive solution - O(2^n) moves
    public static void hanoi(int n, char source, char destination, char auxiliary) {
        if (n == 1) {
            moveCount++;
            System.out.println("Move " + moveCount + ": Move disk 1 from " + source + " to " + destination);
            return;
        }

        // move top n-1 disks from source to auxiliary using destination
        hanoi(n - 1, source, auxiliary, destination);

        // move nth (largest remaining) disk from source to destination
        moveCount++;
        System.out.println("Move " + moveCount + ": Move disk " + n + " from " + source + " to " + destination);

        // move n-1 disks from auxiliary to destination using source
        hanoi(n - 1, auxiliary, destination, source);
    }

    // Returns minimum moves required: 2^n - 1
    public static long minMoves(int n) {
        return (long) Math.pow(2, n) - 1;
    }

    public static void main(String[] args) {
        int disks = 3;
        System.out.println("Hanoi Tower with " + disks + " disks:");
        System.out.println("Minimum moves required: " + minMoves(disks));
        System.out.println();

        moveCount = 0;
        hanoi(disks, 'A', 'C', 'B');

        System.out.println("\nTotal moves: " + moveCount);

        // show move counts for different sizes
        System.out.println("\nDisk count -> Minimum moves:");
        for (int i = 1; i <= 10; i++) {
            System.out.println("  " + i + " disks -> " + minMoves(i) + " moves");
        }
    }
}
