package com.app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
@RequestMapping(path = "/serverSentEvent")
public class ServerSentEventController {
	
	@GetMapping(path = "/sendStreamEvents")
	public SseEmitter sendStreamEvents() {
		
		SseEmitter sseEmitter = new SseEmitter(30*60*1000l);
		try {
			Thread emitterThread = new Thread(()->{
				try {
					for(int i=0; i<=20; i++) {
						sseEmitter.send("Thread Name: "+Thread.currentThread().getName()+", message: "+i);
						Thread.sleep(1000);
					}
					sseEmitter.send("End");
					sseEmitter.complete();
				} catch (Exception e) {
					sseEmitter.completeWithError(e);
				}
			});
			
			emitterThread.start();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sseEmitter;
	}
	
}
