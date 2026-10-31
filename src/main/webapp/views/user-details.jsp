<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<!--  -->
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<c:set var="pageTitle" value="Chi tiết thành viên" scope="request" />

<div class="container-fluid">
  <!-- .row -->
  <div class="row bg-title">
    <div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
      <h4 class="page-title">Chi tiết thành viên</h4>
    </div>
    <div class="col-lg-9 col-sm-8 col-md-8 col-xs-12 text-right">
      <a
        href="${pageContext.request.contextPath}/users"
        class="btn btn-sm btn-primary"
      >
        Quay lại
      </a>
    </div>
  </div>
  <!-- /.row -->

  <!-- .row -->
  <div class="row">
    <div class="col-md-4 col-xs-12">
      <div class="white-box">
        <div class="user-bg">
          <img
            width="100%"
            alt="user"
            src="${pageContext.request.contextPath}/assets/plugins/images/large/img1.jpg"
          />
          <div class="overlay-box">
            <div class="user-content">
              <a href="javascript:void(0)">
                <img
                  src="${pageContext.request.contextPath}/assets/plugins/images/users/genu.jpg"
                  class="thumb-lg img-circle"
                  alt="img"
              />
            </a>
              <h4 class="text-white">
                <c:out value="${details.user.firstName} ${details.user.lastName}" />
              </h4>
              <h5 class="text-white"><c:out value="${details.user.email}" /></h5>
            </div>
          </div>
        </div>

        <div class="m-t-15">
          <p><strong>Quyền:</strong> <c:out value="${details.user.roleName}" /></p>
          <p><strong>Điện thoại:</strong> <c:out value="${details.user.phone}" /></p>
          <p><strong>Quốc gia:</strong> <c:out value="${details.user.country}" /></p>
        </div>
      </div>
    </div>

    <div class="col-md-8 col-xs-12">
      <!-- BEGIN THỐNG KÊ -->
      <div class="row">
        <!--col -->
        <div class="col-lg-4 col-md-4 col-sm-12 col-xs-12">
          <div class="white-box">
            <div class="col-in row">
              <div class="col-xs-12">
                <h3 class="text-right m-t-15 text-danger">${details.todoPercent}%</h3>
              </div>
              <div class="col-xs-12">
                <i data-icon="E" class="linea-icon linea-basic"></i>
                <h5 class="text-muted vb text-center">CHƯA BẮT ĐẦU</h5>
              </div>
              <div class="col-md-12 col-sm-12 col-xs-12">
                <div class="progress">
                  <div
                    class="progress-bar progress-bar-danger"
                    role="progressbar"
                    aria-valuenow="${details.todoPercent}"
                    aria-valuemin="0"
                    aria-valuemax="100"
                    style="width: ${details.todoPercent}%">
                  </div>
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
              <div class="col-xs-12">
                <h3 class="counter text-right m-t-15 text-megna">${details.inProgressPercent}%</h3>
              </div>
              <div class="col-xs-12">
                <i class="linea-icon linea-basic" data-icon="&#xe01b;"></i>
                <h5 class="text-muted vb text-center">ĐANG THỰC HIỆN</h5>
              </div>
              <div class="col-md-12 col-sm-12 col-xs-12">
                <div class="progress">
                  <div
                    class="progress-bar progress-bar-megna"
                    role="progressbar"
                    aria-valuenow="${details.inProgressPercent}"
                    aria-valuemin="0"
                    aria-valuemax="100"
                    style="width: ${details.inProgressPercent}%" >
                </div>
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
              <div class="col-xs-12">
                <h3 class="counter text-right m-t-15 text-primary">${details.donePercent}%</h3>
              </div>
              <div class="col-xs-12">
                <i class="linea-icon linea-basic" data-icon="&#xe00b;"></i>
                <h5 class="text-muted vb text-center">HOÀN THÀNH</h5>
              </div>
              <div class="col-md-12 col-sm-12 col-xs-12">
                <div class="progress">
                  <div
                    class="progress-bar progress-bar-primary"
                    role="progressbar"
                    aria-valuenow="${details.donePercent}"
                    aria-valuemin="0"
                    aria-valuemax="100"
                    style="width: ${details.donePercent}%">
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
        <!-- /.col -->
      </div>
      <!-- END THỐNG KÊ -->
    </div>
  </div>
  <br />
  <!-- /.row -->

  <!-- BEGIN DANH SÁCH CÔNG VIỆC -->
  <h4>DANH SÁCH CÔNG VIỆC</h4>
  <div class="row">
    <div class="col-md-4">
      <div class="white-box">
        <h3 class="box-title">Chưa thực hiện</h3>
        <div class="message-center">
          <c:if test="${empty details.todoTasks}">
            <p class="text-muted">Chưa có công việc</p>
          </c:if>
          <c:forEach items="${details.todoTasks}" var="task">
            <a href="#">
              <div class="mail-contnet">
                <h5><c:out value="${task.taskName}" /></h5>
                <span class="mail-desc"><c:out value="${task.projectName}" /></span>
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
          <c:if test="${empty details.inProgressTasks}">
            <p class="text-muted">Chưa có công việc</p>
          </c:if>
          <c:forEach items="${details.inProgressTasks}" var="task">
            <a href="#">
              <div class="mail-contnet">
                <h5><c:out value="${task.taskName}" /></h5>
                <span class="mail-desc"><c:out value="${task.projectName}" /></span>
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
          <c:if test="${empty details.doneTasks}">
            <p class="text-muted">Chưa có công việc</p>
          </c:if>
          <c:forEach items="${details.doneTasks}" var="task">
            <a href="#">
              <div class="mail-contnet">
                <h5><c:out value="${task.taskName}" /></h5>
                <span class="mail-desc"><c:out value="${task.projectName}" /></span>
                <span class="time">Bắt đầu: ${task.startDateText}</span>
                <span class="time">Kết thúc: ${task.endDateText}</span>
              </div>
            </a>
          </c:forEach>
        </div>
      </div>
    </div>
  </div>
  <!-- END DANH SÁCH CÔNG VIỆC -->
</div>
<!-- /.container-fluid -->
