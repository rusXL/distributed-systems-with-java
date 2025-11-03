Bank uses a worker-per-account model. The bank has 10 accounts, each represented by an AccountWorker. Each account starts with a balance of 10,000 units. For simplicity, balances are shown as integers, and the system allows overdrafts, negative balances are also accepted. The main focus is on concurrency and remote API interaction, not on building complete banking logic.

The bank creates a thread pool of 10 threads, one for each account. Each AccountWorker has a queue of scheduled transactions. When the transfer method runs, it schedules a withdrawal from the source account and a deposit into the target account. Each transaction is designed to take between 3 to 10 seconds to mimic long-running operations.

Since each account works independently, temporary inconsistencies may arise. For instance, the withdrawal from one account might finish before the deposit into the other account takes place. Although the system is eventually consistent, meaning the total funds across all accounts will return to 100,000 units, temporary fluctuations can happen during active transfers.

On top of this core logic, two remote APIs are available: RMI and SOAP.

In the **RMI** folder, I defined an interface (`IBankRemote`) for remote clients. `BankRemote` implements this interface and internally calls the shared `Bank` object. The RMI `Server` starts a registry, registers the `BankRemote` object, and listens for incoming connections.

In the **SOAP** folder, I defined a `IBankSOAP` interface utilizing `@WebService` and `@WebMethod` annotations and implemented it in `BankService`, which also delegates to the same `Bank` instance. The SOAP `Server` publishes an endpoint that clients can access using the generated WSDL.

Finally, the `App` class brings everything together. It starts both the RMI and SOAP servers using one `Bank` instance, allowing the backend to be shared. Then it launches a simple CLI, where transfers are done through the RMI client, and audit and total queries are made using the SOAP client. This shows that the APIs are truly interchangeable: actions made through one API are immediately visible through the other.

So it shows that both RMI and SOAP clients can interact with the same backend effortlessly.

Sample test:

```
RMI server running.
SOAP service running.
1 - Transfer (RMI)
2 - Audit (SOAP)
3 - Total Funds (SOAP)
0 - Exit
Option: 1
From account ID: 1
To account ID: 2
Amount: 50
Transfer successful!

Option: 3
Totals: 100000

Option: 3
Totals: 100000

Option: 3
Totals: 100000

Option: INFO: Operation on account 2
3
Totals: 100050

Option: 3
Totals: 100050

Option: INFO: Operation on account 1
3
Totals: 100000
```
