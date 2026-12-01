\# Question 3 - MPI Ping Pong



\## Objective

To demonstrate communication between two MPI processes using MPJ Express.



\## MPI Functions

1\. MPI.Init()

2\. MPI.COMM\_WORLD.Rank()

3\. Send()

4\. Recv()

5\. MPI.Finalize()



\## Program Working

\- Process 0 sends a number to Process 1.

\- Process 1 increases the number by 1.

\- Process 1 sends the updated number back.

\- Communication continues until the number reaches 10.



\## Execution Command

mpjrun.bat -np 2 -dev multicore -cp bin PingPong



\## Output

Process 0 receives numbers from 1 to 10.

