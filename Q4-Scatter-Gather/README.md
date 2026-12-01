\# Question 4 - MPI Scatter and Gather



\## Objective

To demonstrate collective communication using four MPI processes.



\## Scatter Operation

Process 0 distributes 16 integers among four processes.



\## Processing

Each process receives four integers and doubles each value.



\## Gather Operation

All processed values are collected back at Process 0.



\## Execution Command

mpjrun.bat -np 4 -dev multicore -cp bin ScatterGather



\## Output

\[2, 4, 6, 8, 10, 12, 14, 16, 18, 20, 22, 24, 26, 28, 30, 32]

\## Scatter and Gather Parameters



Both operations use:

1\. Send buffer

2\. Send offset

3\. Send count

4\. Send datatype

5\. Receive buffer

6\. Receive offset

7\. Receive count

8\. Receive datatype

9\. Root process

