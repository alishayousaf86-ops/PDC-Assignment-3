import mpi.*;
public class PingPong {
    public static void main(String[] args) throws Exception {
        MPI.Init(args);
        int rank = MPI.COMM_WORLD.Rank();
        int[] number = new int[1];
        if (rank == 0) {
            number[0] = 0;
            while (number[0] < 10) {
                MPI.COMM_WORLD.Send(number, 0, 1, MPI.INT, 1, 0);
                MPI.COMM_WORLD.Recv(number, 0, 1, MPI.INT, 1, 0);
                System.out.println("Process 0 received: " + number[0]);
            }
        } else if (rank == 1) {
            while (true) {
                MPI.COMM_WORLD.Recv(number, 0, 1, MPI.INT, 0, 0);
                number[0]++;
                MPI.COMM_WORLD.Send(number, 0, 1, MPI.INT, 0, 0);

                if (number[0] >= 10) {
                    break;
                }
            }
        }
        MPI.Finalize();
    }
}
