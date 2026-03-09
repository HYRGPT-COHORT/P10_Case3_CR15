<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<link href="https://fonts.googleapis.com/css?family=Poppins" rel="stylesheet" />

<style>
  .signup-card { box-shadow: 0 0 10px 0 rgba(0,0,0,.3); margin: 3%; padding: 2% 7% 4% 7%; }

  body {
    font-family: "Poppins", sans-serif;
    font-size: 22px;
    margin: 0;
    padding: 0;
    box-sizing: border-box;
    /* Consider removing this; it prevents scrolling on most pages */
    /* overflow-y: hidden; */
  }

  .container { max-width: 1200px; margin: 0 auto; }
  .row { display: flex; flex-wrap: wrap; justify-content: center; }
  .column { flex: 0 0 100%; max-width: 100%; }

  @media (min-width: 768px) {
    .column { flex: 0 0 33.333333%; max-width: 33.333333%; }
  }

  .card-body { text-align: left; }
  .main-heading { font-size: 45px; color: #212529; margin-bottom: 20px; }

  .form-label { margin-bottom: 5px; }

  .form-input {
    font-family: "Poppins", sans-serif;
    font-size: 18px;
    width: 100%;
    padding: 8px;
    background-color: #fff;
    margin-bottom: 15px;
    border: 1px solid #ccc;
    border-radius: 4px;
    box-sizing: border-box;
  }
  .form-input:focus {
    border-color: #2991db;
    box-shadow: 0 0 10px #2991db;
    outline: none;
  }

  .submit-btn {
    background-color: #33b752;
    color: #fff;
    padding: 10px;
    border: none;
    border-radius: 4px;
    cursor: pointer;
    width: 100%;
  }
  .submit-btn:hover { background-color: #218838; }

  .cancelbtn {
    width: auto;
    margin-right: 50%;
    padding: 10px 18px;
    background-color: #f44336;
    border: none;
    cursor: pointer;
    border-radius: 3px;
  }
  .cancelbtn:hover { background-color: red; }
</style>