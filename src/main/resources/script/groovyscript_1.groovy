import com.sap.gateway.ip.core.customdev.util.Message

def Message processData(Message message) {
    String body = message.getBody(String.class)
    body = body.replaceAll('xmlns[^"]*"[^"]*"', '')
    body = body.replaceAll('<d:', '<')
    body = body.replaceAll('</d:', '</')
    body = body.replaceAll('<m:', '<')
    body = body.replaceAll('</m:', '</')
    message.setBody(body)
    return message
}