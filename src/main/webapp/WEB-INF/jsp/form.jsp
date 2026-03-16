<!-- <%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%> -->
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Consultation des notes</title>
    <style>
        body { font-family: Arial; margin: 40px; background-color: #f5f5f5; }
        .container { max-width: 600px; margin: auto; background: white; padding: 30px; border-radius: 8px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
        h1 { color: #333; text-align: center; margin-bottom: 30px; }
        .form-group { margin-bottom: 20px; }
        label { display: block; margin-bottom: 8px; font-weight: bold; color: #555; }
        input, select { 
            width: 100%; 
            padding: 10px; 
            border: 2px solid #e0e0e0; 
            border-radius: 6px; 
            font-size: 16px;
            transition: border-color 0.3s;
        }
        input:focus, select:focus {
            outline: none;
            border-color: #85abd3;
        }
        button { 
            background: #85abd3; 
            color: white; 
            padding: 12px 30px; 
            border: none; 
            border-radius: 6px; 
            cursor: pointer; 
            font-size: 16px;
            width: 100%;
            transition: background 0.3s;
        }
        button:hover { background: rgb(67, 109, 154); }
        .info-test {
            margin-top: 30px;
            padding: 15px;
            background: #f8f9fa;
            border-radius: 6px;
            border-left: 4px solid #85abd3;
        }
        .info-test h3 {
            margin-top: 0;
            color: #555;
            font-size: 16px;
        }
        .info-test ul {
            margin-bottom: 0;
            color: #666;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>📊 Consultation des notes</h1>
        
        <form action="${pageContext.request.contextPath}/resultat" method="post">
            <div class="form-group">
                <label>👨‍🎓 Étudiant :</label>
                <select name="idCandidature" required>
                    <option value="">Sélectionnez un étudiant</option>
                    <option value="1">Candidat 1</option>
                    <option value="2">Candidat 2</option>
                </select>
            </div>
            
            <div class="form-group">
                <label>📚 Matière :</label>
                <select name="idMatiere" required>
                    <option value="">Sélectionnez une matière</option>
                    <option value="1">JAVA</option>
                    <option value="2">PHP</option>
                </select>
            </div>
            
            <button type="submit">Voir les résultats</button>
        </form>
        
        <!-- <div class="info-test">
            <h3>ℹ️ Configuration des paramètres :</h3>
            <ul>
                <li><strong>JAVA</strong> : Seuil 7.0 - Si moyenne différences &lt; 7 → Moyenne, sinon → Max</li>
                <li><strong>PHP</strong> : Seuil 2.0 - Si moyenne différences &lt;= 2 → Min, si > 2 → Moyenne</li>
            </ul>
        </div> -->
    </div>
</body>
</html>