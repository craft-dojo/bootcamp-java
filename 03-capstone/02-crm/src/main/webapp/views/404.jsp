<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!-- JSTL -->
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<c:set var="code" value="404" />
<c:if test="${not empty requestScope.errorCode}">
  <c:set var="code" value="${requestScope.errorCode}" />
</c:if>
<c:if
  test="${empty requestScope.errorCode and not empty requestScope['javax.servlet.error.status_code']}"
>
  <c:set
    var="code"
    value="${requestScope['javax.servlet.error.status_code']}"
  />
</c:if>
<c:set var="isForbidden" value="${code == 403}" />
<c:set var="isServerError" value="${code == 500}" />

<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="utf-8" />
    <meta http-equiv="X-UA-Compatible" content="IE=edge" />
    <meta name="viewport" content="width=device-width, initial-scale=1" />
    <meta name="description" content="" />
    <meta name="author" content="" />
    <link
      rel="icon"
      type="image/png"
      sizes="16x16"
      href="${pageContext.request.contextPath}/assets/plugins/images/favicon.png"
    />

    <title>
      <c:choose> <c:when test="${isForbidden}">403 - Forbidden</c:when> <c:when
      test="${isServerError}">500 - Server Error</c:when> <c:otherwise>404 - Not
      Found</c:otherwise> </c:choose>
    </title>

    <!-- Bootstrap Core CSS -->
    <link
      href="${pageContext.request.contextPath}/assets/bootstrap/dist/css/bootstrap.min.css"
      rel="stylesheet"
    />
    <!-- animation CSS -->
    <link
      href="${pageContext.request.contextPath}/assets/css/animate.css"
      rel="stylesheet"
    />
    <!-- Custom CSS -->
    <link
      href="${pageContext.request.contextPath}/assets/css/style.css"
      rel="stylesheet"
    />
    <!-- color CSS -->
    <link
      href="${pageContext.request.contextPath}/assets/css/colors/blue.css"
      id="theme"
      rel="stylesheet"
    />
    <!-- HTML5 Shim and Respond.js IE8 support of HTML5 elements and media queries -->
    <!-- WARNING: Respond.js doesn't work if you view the page via file:// -->
    <!--[if lt IE 9]>
      <script src="https://oss.maxcdn.com/libs/html5shiv/3.7.0/html5shiv.js"></script>
      <script src="https://oss.maxcdn.com/libs/respond.js/1.4.2/respond.min.js"></script>
    <![endif]-->
  </head>

  <body>
    <!-- Preloader -->
    <div class="preloader">
      <div class="cssload-speeding-wheel"></div>
    </div>

    <section id="wrapper" class="error-page">
      <div class="error-box">
        <div class="error-body text-center">
          <c:choose>
            <c:when test="${isForbidden}">
              <h1>403</h1>
              <h3 class="text-uppercase">Bạn không có quyền truy cập !</h3>
            </c:when>

            <c:when test="${isServerError}">
              <h1>500</h1>
              <h3 class="text-uppercase">Server đang có lỗi !</h3>
            </c:when>

            <c:otherwise>
              <h1>404</h1>
              <h3 class="text-uppercase">Không tìm thấy trang !</h3>
            </c:otherwise>
          </c:choose>

          <p class="text-muted m-t-30 m-b-30">
            YOU SEEM TO BE TRYING TO FIND HIS WAY HOME
          </p>
          <a
            href="${pageContext.request.contextPath}/"
            class="btn btn-info btn-rounded waves-effect waves-light m-b-40"
          >
            Về trang chủ
          </a>
        </div>

        <footer class="footer text-center">2018 &copy; Pixel Admin.</footer>
      </div>
    </section>

    <!-- jQuery -->
    <script src="${pageContext.request.contextPath}/assets/plugins/bower_components/jquery/dist/jquery.min.js"></script>
    <!-- Bootstrap Core JavaScript -->
    <script src="${pageContext.request.contextPath}/assets/bootstrap/dist/js/bootstrap.min.js"></script>
    <script type="text/javascript">
      $(function () {
        $(".preloader").fadeOut();
      });
    </script>
  </body>
</html>
