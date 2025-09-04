
<%@ include file="common/header.jspf"%>
<%@ include file="common/navigation.jspf"%>
<div class="container">
	<h1>Welcome ${name}!!</h1>
	<!-- ***** THIS IS VERY IMPORTANT -->
	<!-- below is an example of how to redirect to a different page from one page. We are firstly going to the homepage and then are able to click a link to go to the page that will show the list of todos -->
	<a href="list-todos">Manage</a> your todos!!
</div>
<%@ include file="common/footer.jspf"%>
