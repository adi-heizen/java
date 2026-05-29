# Multithreading in Java - Exam Notes + Code

## Files

- `1_CurrentThreadDemo.java` - current thread, `sleep()`, name change
- `2_RunnableThreadDemo.java` - `Runnable` method se thread create
- `3_ExtendThreadDemo.java` - `Thread` class extend karke thread
- `4_MultiThreadDemo.java` - multiple threads
- `5_JoinAliveDemo.java` - `join()` and `isAlive()`
- `6_SynchronizationDemo.java` - synchronization and race condition fix
- `7_WaitNotifyDemo.java` - `wait()`, `notify()` producer-consumer demo
- `8_DeadlockDemo.java` - deadlock concept

## Exam-Ready Hinglish Summary

### 1) Multithreading kya hai?
- Ek hi program me multiple threads parallel me kaam karte hain.
- Benefit: CPU utilization better hota hai aur waiting time kam hota hai.

### 2) Thread create karne ke 2 tarike
- `Runnable` implement karo. Ye best practice hai.
- `Thread` class extend karo.

### 3) Main thread
- Program start hote hi `main` thread banta hai.
- Ye child threads create karta hai.

### 4) Important methods
- `start()` thread ko run karta hai.
- `run()` me actual logic hota hai.
- `sleep()` thread ko pause karta hai.
- `join()` ek thread ko dusre thread ke finish hone tak wait karwata hai.
- `isAlive()` batata hai thread chal raha hai ya nahi.

### 5) Priority
- Range: `1` to `10`
- Default: `5`
- High priority ko zyada CPU mil sakta hai, but guarantee nahi hoti.

### 6) Synchronization
- Jab multiple threads same data access karte hain to race condition aa sakti hai.
- `synchronized` ek time pe sirf ek thread ko critical section me allow karta hai.
- Har object ka apna monitor hota hai.

### 7) Synchronized block
- Jab poori method lock nahi karni ho tab use hota hai.
- Syntax: `synchronized(object) { /* critical section */ }`

### 8) wait / notify / notifyAll
- `wait()` thread ko lock chhod kar sleep me bhejta hai.
- `notify()` ek waiting thread ko jagata hai.
- `notifyAll()` sab waiting threads ko jagata hai.
- Ye sirf synchronized context me chalega.

### 9) Deadlock
- Do threads ek dusre ke lock ka wait karte rehte hain.
- Result: dono stuck forever.
- Cause: circular dependency of locks.

## Quick revision lines
- `Runnable` = preferred way.
- `Thread` extend = second way.
- `start()` = new thread start.
- `join()` = wait for thread.
- `isAlive()` = status check.
- `synchronized` = lock.
- `wait/notify` = communication.
- `deadlock` = infinite waiting.

## Compile and run

```bash
cd /workspaces/java/Multithreading
javac *.java
java CurrentThreadDemo
java RunnableThreadDemo
java ExtendThreadDemo
java MultiThreadDemo
java JoinAliveDemo
java SynchronizationDemo
java WaitNotifyDemo
java DeadlockDemo
```

## Note
- `DeadlockDemo` is intentionally made safe with daemon threads so the program does not hang forever.
- For exam writing, remember the theory: deadlock is circular waiting between synchronized locks.
