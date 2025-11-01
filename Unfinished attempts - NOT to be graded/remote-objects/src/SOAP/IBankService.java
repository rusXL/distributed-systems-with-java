package SOAP;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

@WebService
public interface IBankService {

  @WebMethod
  void transfer(int fromIdx, int toIdx, int amount);

  @WebMethod
  int[] audit();

  @WebMethod
  int total();
}
