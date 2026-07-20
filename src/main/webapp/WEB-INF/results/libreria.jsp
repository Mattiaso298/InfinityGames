<%@ page import="java.util.ArrayList" %>
<%@ page import="Model.Prodotto" %>
<%@ page import="Model.ProdottoDAO" %>
<%@ page import="Model.Utente" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c"
          uri="http://java.sun.com/jsp/jstl/core"%>

<jsp:include page="banner.jsp">
    <jsp:param name="pageTitle" value="Libreria"/>
</jsp:include>

<c:choose>
    <c:when test="${utente != null}">
        <div class="contain" >
            <div class="contain_all">

                <p>IN QUESTA SEZIONE PUOI TROVARE I TUOI GIOCHI</p>

                <c:choose>
                    <c:when test="${libreria.size() > 0}">

                        <div id="menu">
                            <c:forEach items="${libreria}" var="prodotto">
                                <div class="contieni">
                                    <div class="img-col">
                                            <%--                                        <a class="sub-img" href="Prodotto?id=${prodotto.id}">--%>
                                            <%--                                            <img src="images/prodotti/${prodotto.images}">--%>
                                        <a class="sub-img" href="Ordine?id=${prodotto.id}">
                                            <img src="images/prodotti/${prodotto.images}">

                                        </a>
                                    </div>
                                    <div class="col-2">
                                        <div class="right-col">
                                            <div class="name-over">
                                                <h5>
                                                        ${prodotto.nome}
                                                    <!-- Mostra la quantità se maggiore di 1 -->
                                                    <c:if test="${prodotto.quantitaPosseduta > 1}">
                                                        <span style="font-size: 12px; color: #131313; margin-left: 10px;">
                                                            (${prodotto.quantitaPosseduta} copie)
                                                        </span>
                                                    </c:if>
                                                </h5>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-2-right">
                                        <div style="float: right">
                                            <p>
                                                    ${prodotto.descrizione}
                                            </p>
                                            <p>Categorie:
                                                <c:forEach items="${prodotto.categorie}" var="categoria" varStatus="status">
                                                    <a class="categoria" href="CategoriaServlet?id=<c:out value="${categoria.id}"/>">
                                                        <c:out value="${categoria.nome}" />
                                                    </a><c:if test="${not status.last}">, </c:if>
                                                </c:forEach>
                                            </p>
                                        </div>
                                    </div>
                                </div>
                            </c:forEach>
                        </div>

                        <!-- PAGINAZIONE CORRETTA -->
                        <div style="position: relative; top: 10px">
                            <c:choose>
                                <c:when test="${pag > 1}">
                                    <a href="?pag=${pag - 1}">&larr; precedente</a>
                                </c:when>
                                <c:otherwise>
                                    <span style="color: gray">&larr; precedente</span>
                                </c:otherwise>
                            </c:choose>
                            &emsp;
                            <c:forEach begin="1" end="${npag}" varStatus="loop">
                                <c:choose>
                                    <c:when test="${loop.index == pag}">
                                        <b>${loop.index}</b>
                                    </c:when>
                                    <c:otherwise>
                                        <a href="?pag=${loop.index}">${loop.index}</a>
                                    </c:otherwise>
                                </c:choose>
                            </c:forEach>
                            &emsp;
                            <c:choose>
                                <c:when test="${pag < npag}">
                                    <a href="?pag=${pag + 1}">successiva &rarr;</a>
                                </c:when>
                                <c:otherwise>
                                    <span style="color: gray">successiva &rarr;</span>
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <h3>NESSUN PRODOTTO</h3>
                    </c:otherwise>
                </c:choose>

            </div>
        </div>
    </c:when>
    <c:otherwise>
        <a href="./login.jsp">Effettua il login</a>
    </c:otherwise>
</c:choose>

<jsp:include page="footer.jsp"/>