Very simple Broker middleware implementation.

The requestor/invoker speak the invocation data language of the format "method|argument".
Marshaller simply converts such a string ("method|argument") to raw bytes send over TCP socket - serialization.

Simple error handling demonstrates how server error for unknown method gets transmitted to the cleint, where ClientProxy raises it as Exception("Error").

Messages are restricted to the size of 256 bytes for simplicity.
Invoker/Requestor are bind to a single RemoteObject for simplicity.
ServerRequestHandler can handle multiple connections with the thread pool, while ClientRequestHanlder was left single-threaded for simplicity.
