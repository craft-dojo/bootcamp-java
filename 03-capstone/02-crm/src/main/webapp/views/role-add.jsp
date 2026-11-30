<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<!--  -->
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<c:set var="pageTitle" scope="request"
  value="${form.edit ? 'Cập nhật quyền' : 'Thêm mới quyền'}"
/>
<c:choose>
  <c:when test="${form.edit}">
    <c:url var="formAction" value="/roles/${form.id}/edit" />
  </c:when>
  <c:otherwise>
    <c:url var="formAction" value="/roles/add" />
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
            class="form-group ${not empty form.errors.name ? 'has-error' : ''}"
          >
            <label class="col-md-12" for="name">Tên quyền</label>
            <div class="col-md-12">
              <input
                type="text"
                id="name"
                name="name"
                placeholder="Tên quyền"
                class="form-control form-control-line"
                value="<c:out value='${form.values.name}' />"
              />
              <c:if test="${not empty form.errors.name}">
                <span class="help-block text-danger">
                  <c:out value="${form.errors.name}"/>
                </span>
              </c:if>
            </div>
          </div>

          <div
            class="form-group ${not empty form.errors.description ? 'has-error' : ''}"
          >
            <label class="col-md-12" for="description">Mô tả</label>
            <div class="col-md-12">
              <input
                type="text"
                id="description"
                name="description"
                placeholder="Mô tả"
                class="form-control form-control-line"
                value="<c:out value='${form.values.description}' />"
              />
              <c:if test="${not empty form.errors.description}">
                <span class="help-block text-danger">
                  <c:out value="${form.errors.description}"/>
                </span>
              </c:if>
            </div>
          </div>

          <div class="form-group">
            <div class="col-sm-12">
              <button type="submit" class="btn btn-success">
                ${form.edit ? 'Cập nhật' : 'Thêm mới'}
              </button>
              <a
                href="${pageContext.request.contextPath}/roles"
                class="btn btn-primary"
              >
                Quay lại
              </a>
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
