<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!-- JSTL: c -->
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!-- JTSL: fn -->
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<c:set
  var="currentPath"
  value="${fn:substringAfter(pageContext.request.requestURI, pageContext.request.contextPath)}"
/>

<div class="navbar-default sidebar" role="navigation">
  <div class="sidebar-nav navbar-collapse slimscrollsidebar">
    <ul class="nav" id="side-menu">
      <li style="padding: 10px 0 0">
        <a
          href="${pageContext.request.contextPath}/"
          class="waves-effect${(empty currentPath or currentPath == '/') ? ' active' : ''}"
        >
          <i class="fa fa-clock-o fa-fw" aria-hidden="true"></i>
          <span class="hide-menu">Dashboard</span>
        </a>
      </li>
      <li>
        <a
          href="${pageContext.request.contextPath}/users"
          class="waves-effect${fn:startsWith(currentPath, '/users') ? ' active' : ''}"
        >
          <i class="fa fa-user fa-fw" aria-hidden="true"></i>
          <span class="hide-menu">Thành viên</span>
        </a>
      </li>
      <li>
        <a
          href="${pageContext.request.contextPath}/roles"
          class="waves-effect${fn:startsWith(currentPath, '/roles') ? ' active' : ''}"
        >
          <i class="fa fa-modx fa-fw" aria-hidden="true"></i>
          <span class="hide-menu">Quyền</span>
        </a>
      </li>
      <li>
        <a
          href="${pageContext.request.contextPath}/groupworks"
          class="waves-effect${fn:startsWith(currentPath, '/groupworks') ? ' active' : ''}"
        >
          <i class="fa fa-table fa-fw" aria-hidden="true"></i>
          <span class="hide-menu">Dự án</span>
        </a>
      </li>
      <li>
        <a
          href="${pageContext.request.contextPath}/tasks"
          class="waves-effect${fn:startsWith(currentPath, '/tasks') ? ' active' : ''}"
        >
          <i class="fa fa-table fa-fw" aria-hidden="true"></i>
          <span class="hide-menu">Công việc</span>
        </a>
      </li>
      <li>
        <a
          href="${pageContext.request.contextPath}/blank"
          class="waves-effect${fn:startsWith(currentPath, '/blank') ? ' active' : ''}"
        >
          <i class="fa fa-columns fa-fw" aria-hidden="true"></i>
          <span class="hide-menu">Blank Page</span>
        </a>
      </li>
      <li>
        <a
          href="${pageContext.request.contextPath}/404"
          class="waves-effect${fn:startsWith(currentPath, '/404') ? ' active' : ''}"
        >
          <i class="fa fa-info-circle fa-fw" aria-hidden="true"></i>
          <span class="hide-menu">Error 404</span>
        </a>
      </li>
    </ul>
  </div>
</div>
