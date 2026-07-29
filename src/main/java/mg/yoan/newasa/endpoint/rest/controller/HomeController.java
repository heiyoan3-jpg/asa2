package mg.yoan.newasa.endpoint.rest.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

  @RequestMapping(
      value = "/",
      method = {RequestMethod.GET, RequestMethod.HEAD})
  public ResponseEntity<String> home() {
    return ResponseEntity.ok("OK");
  }
}
