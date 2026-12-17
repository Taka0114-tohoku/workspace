<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>入力画面</title>
</head>
<body>
  <form action="<%= request.getContextPath() %>/TransferServlet" method="post">
    <p>【result.jsp】</p>
    <button type="submit" name="action" value="jsp_forward">フォワード</button><br>
    <button type="submit" name="action" value="jsp_redirect">リダイレクト</button>

    <p>【UserAddServlet.java】</p>
    <button type="submit" name="action" value="servlet_forward">フォワード</button><br>
    <button type="submit" name="action" value="servlet_redirect">リダイレクト</button>
  </form>
</body>
</html>