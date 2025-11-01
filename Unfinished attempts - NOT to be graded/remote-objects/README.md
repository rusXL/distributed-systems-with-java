In this project, the `Bank` is a straightforward implementation. It manages accounts with an `AtomicInteger` array of size 10, where each index represents an account. Each account starts with 10,000 units. Balances are represented as integers for simplicity; this is not meant to be ready for production. For the same reason, the system allows withdrawals beyond the available balance, which can lead to negative balances. The focus here is not onhandling overdraft errors, but on concurrency and remote APIs.

The bank creates a pool of 10 threads. Each thread manages one account and performs withdrawal or deposit tasks. Each `AccountWorker` has its own queue of transactions. When the `transfer` method is called, it schedules a withdrawal from the source account and a deposit to the target account. Each transaction deliberately takes between 3 and 10 seconds to mimic a long-running operation. Because of this, you may notice temporary inconsistencies: one thread might finish a withdrawal while the corresponding deposit hasn’t gone through yet. Although the balances are atomic, the total amount across accounts can temporarily stray from 100,000. Eventually, it stabilizes back to 100,000. In a real banking system, this would be a problem, and here we illustrate it.

On top of this core logic, two remote APIs are available: RMI and SOAP.

In the **RMI** folder, I defined an interface (`IBankRemote`) for remote clients. `BankRemote` implements this interface and internally calls the shared `Bank` object. The RMI `Server` starts a registry, registers the `BankRemote` object, and listens for incoming connections.

In the **SOAP** folder, I defined a `IBankSOAP` interface utilizing `@WebService` and `@WebMethod` annotations and implemented it in `BankService`, which also delegates to the same `Bank` instance. The SOAP `Server` publishes an endpoint that clients can access using the generated WSDL.

Finally, the `App` class brings everything together. It starts both the RMI and SOAP servers using one `Bank` instance, allowing the backend to be shared. Then it launches a simple CLI, where transfers are done through the RMI client, and audit and total queries are made using the SOAP client. This shows that the APIs are truly interchangeable: actions made through one API are immediately visible through the other.

So it shows that both RMI and SOAP clients can interact with the same backend effortlessly.
