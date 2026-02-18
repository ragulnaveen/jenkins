package com.jenkins.jenkinsController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JenkinsController {
@GetMapping (value="get")
public String add() {
	return "Ragul";
}
@GetMapping (value="get1/{a}")
public String ad(@PathVariable int a) {
	if(a%2==0) {
		return a+"is a even no";
	}
	else {
		return a+"is a odd no";
	}
}
}
