document.addEventListener("DOMContentLoaded", function() {
    fetchTodos(); // 페이지 로드 시 TODO 목록을 가져옴.

    document.getElementById("todoForm").addEventListener("submit", function(event) {
        event.preventDefault(); // 기본 폼 제출 동작 막기
        addTodo(); // 새로운 할 일 추가
    });

});
