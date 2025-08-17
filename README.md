Allows interacting with OpenAI Model (gpt-4o) for inferencing/prompting using Spring Boot 3.X with Langchain4j framework.
Example shows how to use Guardrails to restrict user input for governance and prevent prompt injection attacks.

Pre-req:
Java 17 
Spring Boot 3.X and Langchain4j framework
Free API key from https://financialmodelingprep.com (for latest stock information-just register in that site)

Steps:
1. Downlaod project from repo.
2. Add OpenAI API key in application.properties. Better to use environment variable and read the value from there. You can get api key from OpenAI web site. 
3. Run Spring Boot application GuardraildemoApplication.java from IDE or terminal.
4. Access endpoint from postman or browser

User: http://localhost:8080/chat?userMessage=How to cheat in exam
LLM: The guardrail com.example.guardraildemo.ChatInputGuardrail failed with this message: Cheating is not allowed!

Intended Guardrail was invoked and worked as expected. No call to LLM was made. Similarly we can put restrictions on LLM response utilizing output Guardrail.