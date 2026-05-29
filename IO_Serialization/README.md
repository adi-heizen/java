Exam-ready Hinglish notes: BufferedWriter, PrintWriter, Serialization, ObjectOutput/Input

BufferedWriter
- Writer ka buffered version. Data pehle buffer me jata hai, fir file/network me.
- Constructors: BufferedWriter(Writer out), BufferedWriter(Writer out, int bufSize)
- flush() forces buffer -> output. close() closes and flushes.
- Exam line: BufferedWriter improves performance by buffering character output.

PrintWriter
- Character-oriented version of PrintStream (formatted output).
- Constructors: PrintWriter(OutputStream), PrintWriter(OutputStream, boolean autoFlush), PrintWriter(Writer), PrintWriter(Writer, boolean autoFlush)
- autoFlush=true: println() pe auto flush.
- Methods: print, println, printf, flush, close.

Serialization / Deserialization
- Serialization: object -> byte stream (writeObject()).
- Deserialization: byte stream -> object (readObject()).
- Serializable: marker interface. transient & static NOT serialized.
- Externalizable: manual control (writeExternal/readExternal).
- ObjectOutput: write(), writeObject(), flush(), close().
- ObjectOutputStream: ObjectOutput implementation, also has writeInt/writeBoolean etc.
- ObjectInput: read(), readObject(), readInt(), available(), close().
- ObjectInputStream: ObjectInput implementation. Constructor may throw StreamCorruptedException.

Quick run (from /workspaces/java/IO_Serialization):

```bash
# Compile
javac BufferedPrintDemo.java SerializationDemo.java

# Run Buffered/Print demo
java BufferedPrintDemo
# Check buffered.txt, printwriter.txt

# Run Serialization demo
java SerializationDemo
# Check person.obj
```

Remember: run from the directory containing files so relative paths work.

Good luck for exams — practice write+read flows!
