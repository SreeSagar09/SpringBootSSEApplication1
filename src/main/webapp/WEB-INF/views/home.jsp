<html>
	<head>
		<script>
			function getSseEventData(){
				var dataSpanElement = document.getElementById("dataSpanId");
				const eventSource = new EventSource("${pageContext.request.contextPath}/serverSentEvent/sendStreamEvents")
				
				eventSource.onmessage =(event)=>{
					dataSpanElement.insertAdjacentHTML("beforeend", event.data+"<br/>");
				}
				
				eventSource.addEventListener("//End", (event)=>{
					console.log("end of the event stream");
					eventSource.close();
				});
				
				eventSource.onerror = function(){
					console.log("stream error");
					eventSource.close();
				}
			}
		</script>
	</head>
	<body>
		<h2>Home page</h2>
		<button onClick="getSseEventData();">Get Data</button>
		</br><span id="dataSpanId" />
	</body>
</html>