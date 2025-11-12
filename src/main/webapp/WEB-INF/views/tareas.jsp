<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8"/>
  <title>MiniTareas</title>
  <style>
    body { font-family: system-ui, sans-serif; max-width: 820px; margin: 2rem auto; }
    .ok { background: #e6ffed; border: 1px solid #b7ebc0; padding: .5rem .75rem; margin-bottom: .75rem; }
    .err { background: #ffecec; border: 1px solid #ffb3b3; padding: .5rem .75rem; margin-left: .5rem; }
    .item { margin: .5rem 0; }
    .done { text-decoration: line-through; color: #666; }
    form.inline { display: inline; }
    .card { border: 1px solid #ddd; border-radius: 8px; padding: 1rem; margin-top: 1rem; }
    label { display:block; margin:.5rem 0 .25rem; }
    input[type=text]{ width:100%; padding:.5rem; }
    button{ padding:.4rem .8rem; }
  </style>
</head>
<body>
  <h1>MiniTareas</h1>

  <c:if test='${not empty flash}'>
    <c:if test='${not empty flash.success}'><div class="ok"><c:out value='${flash.success}'/></div></c:if>
    <c:if test='${not empty flash.error}'><div class="err"><c:out value='${flash.error}'/></div></c:if>
  </c:if>

  <form method="get" action='${pageContext.request.contextPath}/tareas'>
    <input type="hidden" name="action" value="list" />
    <label>Estado
      <select name="estado">
    <option value="TODAS" ${param.estado=='TODAS' ? 'selected' : ''}>Todas</option>
    <option value="PENDIENTE" ${param.estado=='PENDIENTE' ? 'selected' : ''}>Pendientes</option>
    <option value="COMPLETADA" ${param.estado=='COMPLETADA' ? 'selected' : ''}>Completadas</option>
</select>
    </label>
    <button type="submit">Filtrar</button>
  </form>

  <p><strong>Total:</strong> ${total} — <strong>Completadas:</strong> ${completadas}</p>

  <div class="card">
    <h2>Nueva tarea</h2>
    <c:set var="data" value='${flash.data}'/>
    <form method="post" action='${pageContext.request.contextPath}/tareas'>
      <input type="hidden" name="action" value="create"/>
      <label>Título</label>
      <input name="titulo" value='${data.titulo}'/>
      <c:if test='${not empty data.errors.titulo}'>
        <span class="err"><c:out value='${data.errors.titulo}'/></span>
      </c:if>

      <label>Descripción</label>
      <input name="descripcion" value='${data.descripcion}'/>
      <c:if test='${not empty data.errors.descripcion}'>
        <span class="err"><c:out value='${data.errors.descripcion}'/></span>
      </c:if>

      <div style="margin-top:.75rem">
        <button type="submit" >Crear</button>
      </div>
    </form>
  </div>

  <h2 style="margin-top:2rem">Listado</h2>
  <c:choose>
    <c:when test='${empty tareas}'>
      <p>No hay tareas.</p>
    </c:when>
    <c:otherwise>
      <ul>
        <c:forEach var="t" items='${tareas}'>
          <li class="item">
            <c:choose>
              <c:when test='${t.estado == "COMPLETADA"}'>
                <span class="done"><c:out value='${t.titulo}'/> — <c:out value='${t.descripcion}'/></span>
                <span class="done"> [COMPLETADA]</span>
              </c:when>
              <c:otherwise>
                <strong><c:out value='${t.titulo}'/></strong> — <c:out value='${t.descripcion}'/>
                <form class="inline" method="post" action='${pageContext.request.contextPath}/tareas'>
                  <input type="hidden" name="action" value="complete"/>
                  <input type="hidden" name="id" value='${t.id}'/>
                  <button type="submit">Marcar completada</button>
                </form>
              </c:otherwise>
            </c:choose>
          </li>
        </c:forEach>
      </ul>
    </c:otherwise>
  </c:choose>

</body>
</html>