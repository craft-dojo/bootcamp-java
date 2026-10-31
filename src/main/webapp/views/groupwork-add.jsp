<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<!--  -->
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<c:set
  var="pageTitle"
  scope="request"
  value="${form.edit ? 'Cập nhật dự án' : 'Thêm mới dự án'}"
/>
<c:choose>
  <c:when test="${form.edit}">
    <c:url var="formAction" value="/groupworks/${form.id}/edit" />
  </c:when>
  <c:otherwise>
    <c:url var="formAction" value="/groupworks/add" />
  </c:otherwise>
</c:choose>

<div class="container-fluid">
  <!-- .row -->
  <div class="row bg-title">
    <div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
      <h4 class="page-title"><c:out value="${pageTitle}" /></h4>
    </div>
  </div>
  <!-- /.row -->

  <!-- .row -->
  <div class="row">
    <div class="col-md-2 col-12"></div>
    <div class="col-md-8 col-xs-12">
      <div class="white-box">
        <form
          class="form-horizontal form-material"
          action="${formAction}"
          method="post"
        >
          <div
            class="form-group ${not empty form.errors.projectName ? 'has-error' : ''}"
          >
            <label class="col-md-12" for="projectName">Tên dự án</label>
            <div class="col-md-12">
              <input
                type="text"
                id="projectName"
                name="projectName"
                placeholder="Tên dự án"
                class="form-control form-control-line"
                value="<c:out value='${form.values.projectName}' />"
              />
              <c:if test="${not empty form.errors.projectName}">
                <span class="help-block text-danger">
                  <c:out value="${form.errors.projectName}" />
                </span>
              </c:if>
            </div>
          </div>

          <div
            class="form-group ${not empty form.errors.startDate ? 'has-error' : ''}"
          >
            <label class="col-md-12" for="startDate">Ngày bắt đầu</label>
            <div class="col-md-12">
              <input
                type="date"
                id="startDate"
                name="startDate"
                class="form-control form-control-line"
                value="<c:out value='${form.values.startDate}' />"
              />
              <c:if test="${not empty form.errors.startDate}">
                <span class="help-block text-danger">
                  <c:out value="${form.errors.startDate}" />
                </span>
              </c:if>
            </div>
          </div>

          <div
            class="form-group ${not empty form.errors.endDate ? 'has-error' : ''}"
          >
            <label class="col-md-12" for="endDate">Ngày kết thúc</label>
            <div class="col-md-12">
              <input
                type="date"
                id="endDate"
                name="endDate"
                class="form-control form-control-line"
                value="<c:out value='${form.values.endDate}' />"
              />
              <c:if test="${not empty form.errors.endDate}">
                <span class="help-block text-danger">
                  <c:out value="${form.errors.endDate}" />
                </span>
              </c:if>
            </div>
          </div>

          <div
            class="form-group ${not empty form.errors.statusId ? 'has-error' : ''}"
          >
            <label class="col-md-12" for="statusId">Trạng thái</label>
            <div class="col-md-12">
              <select
                id="statusId"
                name="statusId"
                class="form-control form-control-line"
              >
                <option value="">-- Chọn trạng thái --</option>
                <c:forEach items="${statuses}" var="status">
                  <option
                    value="${status.id}"
                    ${form.values.statusId eq status.id ? 'selected' : ''}
                  >
                    <c:out value="${status.statusName}" />
                  </option>
                </c:forEach>
              </select>
              <c:if test="${not empty form.errors.statusId}">
                <span class="help-block text-danger">
                  <c:out value="${form.errors.statusId}" />
                </span>
              </c:if>
            </div>
          </div>

          <div class="form-group">
            <div class="col-sm-12">
              <button type="submit" class="btn btn-success">Lưu lại</button>
              <a
                href="${pageContext.request.contextPath}/groupworks"
                class="btn btn-primary"
                >Quay lại</a
              >
            </div>
          </div>
        </form>
      </div>
    </div>
    <div class="col-md-2 col-12"></div>
  </div>
  <!-- /.row -->
</div>
<!-- /.container-fluid -->
