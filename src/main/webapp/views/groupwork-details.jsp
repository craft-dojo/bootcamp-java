<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<!--  -->
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<c:set var="pageTitle" value="Chi tiết dự án" scope="request" />

<div class="container-fluid">
  <div class="row bg-title">
    <div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
      <h4 class="page-title">Chi tiết dự án</h4>
    </div>
    <div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
      <ol class="breadcrumb">
        <li>
          <a href="${pageContext.request.contextPath}/groupworks">Dự án</a>
        </li>
        <li class="active">
          <c:out value="${details.project.projectName}" />
        </li>
      </ol>
    </div>
    <!-- /.col-lg-12 -->
  </div>

  <div class="row">
    <div class="col-xs-12">
      <p class="text-muted">
        <strong><c:out value="${details.project.projectName}" /></strong>
        &middot; ${details.project.startDateText} -
        ${details.project.endDateText} &middot;
        <c:out value="${details.project.statusName}" />
      </p>
    </div>
  </div>

  <!-- BEGIN THỐNG KÊ -->
  <div class="row">
    <!--col -->
    <div class="col-lg-4 col-md-4 col-sm-12 col-xs-12">
      <div class="white-box">
        <div class="col-in row">
          <div class="col-md-6 col-sm-6 col-xs-6">
            <i data-icon="E" class="linea-icon linea-basic"></i>
            <h5 class="text-muted vb">CHƯA BẮT ĐẦU</h5>
          </div>
          <div class="col-md-6 col-sm-6 col-xs-6">
            <h3 class="counter text-right m-t-15 text-danger">${details.todoPercent}%</h3>
          </div>
          <div class="col-md-12 col-sm-12 col-xs-12">
            <div class="progress">
              <div
                class="progress-bar progress-bar-danger"
                role="progressbar"
                aria-valuenow="${details.todoPercent}"
                aria-valuemin="0"
                aria-valuemax="100"
                style="width: ${details.todoPercent}%"
              ></div>
            </div>
          </div>
        </div>
      </div>
    </div>
    <!-- /.col -->
    <!--col -->
    <div class="col-lg-4 col-md-4 col-sm-12 col-xs-12">
      <div class="white-box">
        <div class="col-in row">
          <div class="col-md-6 col-sm-6 col-xs-6">
            <i class="linea-icon linea-basic" data-icon="&#xe01b;"></i>
            <h5 class="text-muted vb">ĐANG THỰC HIỆN</h5>
          </div>
          <div class="col-md-6 col-sm-6 col-xs-6">
            <h3 class="counter text-right m-t-15 text-megna">${details.inProgressPercent}%</h3>
          </div>
          <div class="col-md-12 col-sm-12 col-xs-12">
            <div class="progress">
              <div
                class="progress-bar progress-bar-megna"
                role="progressbar"
                aria-valuenow="${details.inProgressPercent}"
                aria-valuemin="0"
                aria-valuemax="100"
                style="width: ${details.inProgressPercent}%"
              ></div>
            </div>
          </div>
        </div>
      </div>
    </div>
    <!-- /.col -->
    <!--col -->
    <div class="col-lg-4 col-md-4 col-sm-12 col-xs-12">
      <div class="white-box">
        <div class="col-in row">
          <div class="col-md-6 col-sm-6 col-xs-6">
            <i class="linea-icon linea-basic" data-icon="&#xe00b;"></i>
            <h5 class="text-muted vb">HOÀN THÀNH</h5>
          </div>
          <div class="col-md-6 col-sm-6 col-xs-6">
            <h3 class="counter text-right m-t-15 text-primary">${details.donePercent}%</h3>
          </div>
          <div class="col-md-12 col-sm-12 col-xs-12">
            <div class="progress">
              <div
                class="progress-bar progress-bar-primary"
                role="progressbar"
                aria-valuenow="${details.donePercent}"
                aria-valuemin="0"
                aria-valuemax="100"
                style="width: ${details.donePercent}%"
              ></div>
            </div>
          </div>
        </div>
      </div>
    </div>
    <!-- /.col -->
  </div>
  <!-- END THỐNG KÊ -->

  <!-- BEGIN DANH SÁCH CÔNG VIỆC -->
  <c:if test="${empty details.members}">
    <div class="row">
      <div class="col-xs-12">
        <p class="text-muted">Dự án chưa có công việc nào.</p>
      </div>
    </div>
  </c:if>

  <c:forEach items="${details.members}" var="member">
    <div class="row">
      <div class="col-xs-12">
        <c:choose>
          <c:when test="${not empty member.userId}">
            <a
              href="${pageContext.request.contextPath}/users/${member.userId}/details"
              class="group-title"
            >
              <img
                width="30"
                src="${pageContext.request.contextPath}/assets/plugins/images/users/pawandeep.jpg"
                class="img-circle"
              />
              <span><c:out value="${member.fullName}" /></span>
            </a>
          </c:when>
          <c:otherwise>
            <a href="javascript:void(0)" class="group-title">
              <img
                width="30"
                src="${pageContext.request.contextPath}/assets/plugins/images/users/pawandeep.jpg"
                class="img-circle"
              />
              <span>Chưa giao</span>
            </a>
          </c:otherwise>
        </c:choose>
      </div>

      <div class="col-md-4">
        <div class="white-box">
          <h3 class="box-title">Chưa thực hiện</h3>
          <div class="message-center">
            <c:forEach items="${member.todoTasks}" var="task">
              <a href="${pageContext.request.contextPath}/tasks/${task.id}/edit">
                <div class="mail-contnet">
                  <h5><c:out value="${task.taskName}" /></h5>
                  <span class="time">Bắt đầu: ${task.startDateText}</span>
                  <span class="time">Kết thúc: ${task.endDateText}</span>
                </div>
              </a>
            </c:forEach>
          </div>
        </div>
      </div>

      <div class="col-md-4">
        <div class="white-box">
          <h3 class="box-title">Đang thực hiện</h3>
          <div class="message-center">
            <c:forEach items="${member.inProgressTasks}" var="task">
              <a href="${pageContext.request.contextPath}/tasks/${task.id}/edit">
                <div class="mail-contnet">
                  <h5><c:out value="${task.taskName}" /></h5>
                  <span class="time">Bắt đầu: ${task.startDateText}</span>
                  <span class="time">Kết thúc: ${task.endDateText}</span>
                </div>
              </a>
            </c:forEach>
          </div>
        </div>
      </div>

      <div class="col-md-4">
        <div class="white-box">
          <h3 class="box-title">Đã hoàn thành</h3>
          <div class="message-center">
            <c:forEach items="${member.doneTasks}" var="task">
              <a href="${pageContext.request.contextPath}/tasks/${task.id}/edit">
                <div class="mail-contnet">
                  <h5><c:out value="${task.taskName}" /></h5>
                  <span class="time">Bắt đầu: ${task.startDateText}</span>
                  <span class="time">Kết thúc: ${task.endDateText}</span>
                </div>
              </a>
            </c:forEach>
          </div>
        </div>
      </div>
    </div>
  </c:forEach>
  <!-- END DANH SÁCH CÔNG VIỆC -->
</div>
<!-- /.container-fluid -->
