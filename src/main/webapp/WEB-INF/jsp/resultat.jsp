<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Résultat détaillé</title>
    <style>
        body { 
            font-family: 'Segoe UI', Arial, sans-serif; 
            margin: 40px; 
            background-color: #f5f5f5;
        }
        .container { 
            max-width: 700px; 
            margin: auto; 
            background: white; 
            padding: 30px; 
            border-radius: 10px; 
            box-shadow: 0 4px 20px rgba(0,0,0,0.1);
        }
        h1 {
            color: #333;
            text-align: center;
            margin-bottom: 30px;
            font-size: 28px;
        }
        .student-info {
            background: #f8f9fa;
            padding: 15px 20px;
            border-radius: 8px;
            margin-bottom: 25px;
            border-left: 4px solid #85abd3;
        }
        .student-info h2 {
            margin: 0 0 10px 0;
            color: #555;
            font-size: 18px;
        }
        .student-info p {
            margin: 5px 0;
            color: #666;
        }
        .stats-grid {
            display: grid;
            grid-template-columns: repeat(3, 1fr);
            gap: 20px;
            margin-bottom: 30px;
        }
        .stat-card {
            background: #f8f9fa;
            padding: 20px;
            border-radius: 8px;
            text-align: center;
            border: 1px solid #e0e0e0;
        }
        .stat-card .label {
            color: #666;
            font-size: 14px;
            text-transform: uppercase;
            letter-spacing: 1px;
            margin-bottom: 10px;
        }
        .stat-card .value {
            color: #333;
            font-size: 32px;
            font-weight: bold;
        }
        .stat-card.min { border-top: 4px solid #ff9800; }
        .stat-card.max { border-top: 4px solid #4caf50; }
        .stat-card.moy { border-top: 4px solid #2196f3; }
        
        .calculation-info {
            background: #e3f2fd;
            padding: 20px;
            border-radius: 8px;
            margin-bottom: 25px;
        }
        .calculation-info h3 {
            margin: 0 0 15px 0;
            color: #1976d2;
            font-size: 18px;
        }
        .info-row {
            display: flex;
            justify-content: space-between;
            padding: 10px 0;
            border-bottom: 1px solid #bbdefb;
        }
        .info-row:last-child {
            border-bottom: none;
        }
        .info-label {
            font-weight: 500;
            color: #555;
        }
        .info-value {
            font-weight: bold;
            color: #1976d2;
        }
        
        .final-result {
            text-align: center;
            padding: 25px;
            border-radius: 8px;
            margin: 25px 0;
        }
        .final-result.success {
            background: #e8f5e8;
            border: 2px solid #4caf50;
        }
        .final-result.failure {
            background: #ffebee;
            border: 2px solid #f44336;
        }
        .final-label {
            font-size: 16px;
            color: #555;
            margin-bottom: 10px;
        }
        .final-note {
            font-size: 48px;
            font-weight: bold;
        }
        .final-resolution {
            font-size: 18px;
            margin-top: 10px;
        }
        .final-result.success .final-note { color: #4caf50; }
        .final-result.failure .final-note { color: #f44336; }
        
        .back-btn {
            display: inline-block;
            padding: 12px 30px;
            background: #85abd3;
            color: white;
            text-decoration: none;
            border-radius: 6px;
            font-size: 16px;
            transition: background 0.3s;
            margin-top: 20px;
        }
        .back-btn:hover {
            background: rgb(67, 109, 154);
        }
        .text-center {
            text-align: center;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>📋 Résultat détaillé</h1>
        
        <!-- Informations étudiant/matière -->
        <div class="student-info">
            <h2>👨‍🎓 Étudiant : ${etudiantNom}</h2>
            <h2>📚 Matière : ${matiereNom}</h2>
        </div>
        
        <!-- Statistiques de base -->
        <div class="stats-grid">
            <div class="stat-card min">
                <div class="label">Note minimale</div>
                <div class="value">${min}</div>
            </div>
            <div class="stat-card max">
                <div class="label">Note maximale</div>
                <div class="value">${max}</div>
            </div>
            <div class="stat-card moy">
                <div class="label">Moyenne</div>
                <div class="value">${moyenne}</div>
            </div>
        </div>
        
        <!-- Informations de calcul -->
        <div class="calculation-info">
            <h3>⚙️ Paramètres de calcul</h3>
            <div class="info-row">
                <span class="info-label">Moyenne des différences entre notes :</span>
                <span class="info-value">${moyenneDifferences}</span>
            </div>
            <div class="info-row">
                <span class="info-label">Résolution appliquée :</span>
                <span class="info-value">${resolution}</span>
            </div>
        </div>
        
        <!-- Résultat final -->
        <div class="final-result ${conditionRemplie ? 'success' : 'failure'}">
            <div class="final-label">Note finale</div>
            <div class="final-note">${noteFinale}/20</div>
        </div>
        
        <div class="text-center">
            <a href="${pageContext.request.contextPath}/form" class="back-btn">← Nouvelle consultation</a>
        </div>
    </div>
</body>
</html>