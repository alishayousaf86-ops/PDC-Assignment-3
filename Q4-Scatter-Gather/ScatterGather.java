import mpi.*;
public class ScatterGather {
    public static void main(String[] args) throws Exception {
        MPI.Init(args);
        int rank = MPI.COMM_WORLD.Rank();
        int[] data = new int[16];
        int[] part = new int[4];
        int[] result = new int[16];
        if (rank == 0) {
            for (int i = 0; i < 16; i++)
                data[i] = i + 1;
        }
        MPI.COMM_WORLD.Scatter(data, 0, 4, MPI.INT,
                part, 0, 4, MPI.INT, 0);
        for (int i = 0; i < 4; i++)
            part[i] *= 2;

        MPI.COMM_WORLD.Gather(part, 0, 4, MPI.INT,
                result, 0, 4, MPI.INT, 0);
        if (rank == 0)
            System.out.println(java.util.Arrays.toString(result));
        MPI.Finalize();
    }
}