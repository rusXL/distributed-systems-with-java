# Hamming Number Generator

This implementation follows the design specified in the task, creating a pipeline of threads that communicate through blocking queues.

### How it Works

The core of the application is a set of concurrent tasks that work together to generate the sequence of Hamming numbers:

- **`Merge`**: This task is the heart of the algorithm. It maintains a list of the next available number from each of the three `Multiplier` queues. Because each multiplier processes numbers in ascending order, their output queues are also always sorted. The `Merge` task continuously selects the smallest value from its list. If multiple queues produce the same smallest number (e.g., 6 can be 2*3 and 3*2), all duplicates are consumed (`marked as null`) to ensure each Hamming number is processed only once. This guarantees that the output is a strictly increasing sequence of unique Hamming numbers.

- **`Copy`**: This task takes a number from the `Merge` output and duplicates it to several output queues. It feeds the generated numbers to the `Print` task and back to the multipliers to generate the next candidates.

- **`Multiplier`**: There are three instances of this task, one for each prime factor (2, 3, and 5). Each multiplier takes a number, multiplies it by its factor, and passes it on to the `Merge` task.

- **`Print`**: This task simply takes the generated Hamming numbers and prints them to the console.

### Sample Flow

1.  **Start**: The system is initialized by putting `1` into the queue for the `Copy` task.

2.  **Output: 1**

    - `Copy` sends `1` to `Print` and to the three `Multiplier` tasks.
    - The multipliers produce `2`, `3`, and `5`.
    - `Merge`'s internal list of candidates becomes `[2, 3, 5]`. The minimum is `2`.

3.  **Output: 2**

    - `Merge` sends `2` to `Copy`.
    - `Copy` sends `2` to `Print` and back to the multipliers.
    - `Merge` refills its list from the `mult_by_2` queue (which processed `2*1=2`). The next number it processes is `2*2=4`.
    - `Merge`'s list is now `[4, 3, 5]`. The minimum is `3`.

4.  **Output: 3**

    - `Merge` sends `3` to `Copy`.
    - `Copy` sends `3` to `Print` and back to the multipliers.
    - `Merge` refills its list from the `mult_by_3` queue (which processed `3*1=3`). The next number it processes is `2*3=6`.
    - `Merge`'s list is now `[4, 6, 5]`. The minimum is `4`.

5.  **Output: 4**

    - `Merge` sends `4` to `Copy`.
    - `Copy` sends `4` to `Print` and back to the multipliers.
    - `Merge` refills its list from the `mult_by_2` queue (which processed `2*2=4`). The next number it processes is `3*2=6`.
    - `Merge`'s list is now `[6, 6, 5]`. The minimum is `5`.

6.  **Output: 5**

    - `Merge` sends `5` to `Copy`.
    - `Copy` sends `5` to `Print` and back to the multipliers.
    - `Merge` refills its list from the `mult_by_5` queue (which processed `5*1=5`). The next number it processes is `2*5=10`.
    - `Merge`'s list is now `[6, 6, 10]`.

7.  **Output: 6 (Handling Duplicates)**
    - The minimum value in `Merge`'s list is now `6`.
    - `Merge` sends `6` to `Copy`.
    - Crucially, `Merge` sees that `6` appears twice in its list (`[6, 6, 10]`). It consumes both values, marking them as `null`. This prevents `6` from being processed a second time.
    - The next numbers to be processed by `mult_by_2` and `mult_by_3` will be taken to refill the list, and the process continues with the next unique Hamming number.

### Execution and Concurrency

- **Thread Pool**: The `Main` class uses an `ExecutorService` (a fixed-size thread pool) to manage and run all the concurrent tasks. This is an efficient way to handle a set of worker threads.

- **Graceful Shutdown**: The program doesn't run forever. A `CountDownLatch` is initialized with the desired number of Hamming numbers to generate. The `Print` task decrements the latch each time it prints a number. The main thread waits on this latch (`latch.await()`) and shuts down the executor service once the count reaches zero, stopping all threads gracefully.

- **Synchronization**: For synchronization between the threads, this solution uses a `CustomBlockingQueue`. This is a custom implementation of a blocking queue that uses `wait()`, `notifyAll()`, and `synchronized` blocks to manage thread-safe operations.
