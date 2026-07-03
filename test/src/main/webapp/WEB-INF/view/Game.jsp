<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Game</title>
<style>
    body {
        font-family: 'Segoe UI', Arial, sans-serif;
        background: #1a1a2e;
        color: #e0e0e0;
        margin: 0;
        padding: 20px;
    }
    .container {
        max-width: 800px;
        margin: 0 auto;
        background: #16213e;
        border-radius: 12px;
        padding: 30px;
        box-shadow: 0 8px 32px rgba(0,0,0,0.3);
    }
    h1 {
        color: #f0c040;
        text-align: center;
        border-bottom: 2px solid #f0c040;
        padding-bottom: 10px;
        margin-top: 0;
    }
    h2 {
        color: #a0c4ff;
        margin-top: 25px;
        border-bottom: 1px solid #334;
        padding-bottom: 5px;
    }
    .info-grid {
        display: grid;
        grid-template-columns: 1fr 1fr;
        gap: 10px;
    }
    .info-item {
        display: flex;
        justify-content: space-between;
        padding: 8px 12px;
        background: #0f3460;
        border-radius: 6px;
    }
    .info-item .label {
        color: #a0c4ff;
        font-weight: bold;
    }
    .info-item .value {
        color: #e0e0e0;
    }
    .full-width {
        grid-column: 1 / -1;
    }
    .btn {
        padding: 12px 40px;
        font-size: 16px;
        font-weight: bold;
        border: none;
        border-radius: 8px;
        cursor: pointer;
    }
    .btn-gold {
        background: #f0c040;
        color: #1a1a2e;
    }
    .btn-red {
        background: #c0392b;
        color: #fff;
    }
    .btn-green {
        background: #27ae60;
        color: #fff;
    }
    .btn-gray {
        background: #555;
        color: #aaa;
    }
    .hp-bar-bg {
        background: #333;
        border-radius: 6px;
        height: 20px;
        width: 100%;
        margin: 5px 0;
    }
    .hp-bar-fill {
        background: linear-gradient(90deg, #e74c3c, #f39c12);
        height: 20px;
        border-radius: 6px;
        transition: width 0.3s;
    }
    .action-row {
        display: flex;
        justify-content: center;
        gap: 15px;
        margin-top: 15px;
        flex-wrap: wrap;
    }
</style>
</head>
<body>

<div class="container">

<h1>Welcome, ${characterStatus.character.name}!</h1>

<% if (request.getAttribute("message") != null) { %>
    <div style="background:#0f3460; color:#f0c040; padding:10px; border-radius:6px; margin-bottom:15px; text-align:center;">
        <%= request.getAttribute("message") %>
    </div>
<% } %>

<h2>Basic Info</h2>
<div class="info-grid">
    <div class="info-item">
        <span class="label">Name</span>
        <span class="value">${characterStatus.character.name}</span>
    </div>
    <div class="info-item">
        <span class="label">Gender</span>
        <span class="value">${characterStatus.character.gender}</span>
    </div>
    <div class="info-item">
        <span class="label">Race</span>
        <span class="value">${characterStatus.raceName}</span>
    </div>
    <div class="info-item">
        <span class="label">Realm</span>
        <span class="value">${characterStatus.realmName}</span>
    </div>
    <div class="info-item">
        <span class="label">Dao Heart</span>
        <span class="value">${characterStatus.daoHeartName}</span>
    </div>
    <div class="info-item">
        <span class="label">Bloodline</span>
        <span class="value">${characterStatus.bloodlineName}</span>
    </div>
    <div class="info-item">
        <span class="label">Soul</span>
        <span class="value">${characterStatus.soulName}</span>
    </div>
    <div class="info-item">
        <span class="label">Talent</span>
        <span class="value">${characterStatus.talentName}</span>
    </div>
    <div class="info-item">
        <span class="label">Constitution</span>
        <span class="value">${characterStatus.constitutionName}</span>
    </div>
    <div class="info-item">
        <span class="label">Physique</span>
        <span class="value">${characterStatus.physiqueName}</span>
    </div>
    <div class="info-item">
        <span class="label">True Fate</span>
        <span class="value">${characterStatus.trueFateName}</span>
    </div>
    <div class="info-item">
        <span class="label">Fate Palace</span>
        <span class="value">${characterStatus.fatePalaceName}</span>
    </div>
</div>

<h2>Cultivation Stats</h2>
<div class="info-grid">
    <div class="info-item">
        <span class="label">Dao Comprehension</span>
        <span class="value">${characterStatus.character.daoComprehension}</span>
    </div>
    <div class="info-item">
        <span class="label">Life Wheel</span>
        <span class="value">${characterStatus.character.lifeWheel}</span>
    </div>
    <div class="info-item">
        <span class="label">Longevity Blood</span>
        <span class="value">${characterStatus.character.longevityBlood}</span>
    </div>
    <div class="info-item">
        <span class="label">Blood Energy</span>
        <span class="value">${characterStatus.character.bloodEnergy}</span>
    </div>
    <div class="info-item">
        <span class="label">Spiritual Sense</span>
        <span class="value">${characterStatus.character.spiritualSense}</span>
    </div>
    <div class="info-item">
        <span class="label">Meridians</span>
        <span class="value">${characterStatus.character.meridians}</span>
    </div>
    <div class="info-item">
        <span class="label">Destiny</span>
        <span class="value">${characterStatus.character.destiny}</span>
    </div>
    <div class="info-item">
        <span class="label">Karma</span>
        <span class="value">${characterStatus.character.karma}</span>
    </div>
    <div class="info-item full-width">
        <span class="label">Battle Experience</span>
        <span class="value">${characterStatus.character.battleExperience}</span>
    </div>
    <div class="info-item full-width">
        <span class="label">Cultivation EXP</span>
        <span class="value">${characterStatus.character.cultivationExp}</span>
    </div>
</div>

<div style="text-align:center; margin-top:25px;">
    <form method="post" action="GameServlet">
        <input type="hidden" name="action" value="meditate">
        <button type="submit" class="btn btn-gold">Meditate (+10 EXP)</button>
    </form>
</div>

<h2>Combat</h2>

<% model.Monster m = (model.Monster) request.getAttribute("monster"); %>

<% if (m == null) { %>
    <div class="action-row">
        <form method="post" action="GameServlet">
            <input type="hidden" name="action" value="start_combat">
            <button type="submit" class="btn btn-red">Start Battle</button>
        </form>
    </div>
<% } else if (!m.isAlive()) { %>
    <div class="info-item full-width" style="background:#1e5631; text-align:center;">
        <span style="color:#f0c040; font-size:18px;">Victory! You defeated the <%= m.getName() %>!</span>
    </div>
    <div class="action-row">
        <form method="post" action="GameServlet">
            <input type="hidden" name="action" value="start_combat">
            <button type="submit" class="btn btn-red">Next Battle</button>
        </form>
    </div>
<% } else { %>
    <div class="info-item" style="grid-column:1/-1;">
        <span class="label">Monster</span>
        <span class="value" style="color:#e74c3c; font-weight:bold;"><%= m.getName() %></span>
    </div>
    <div class="info-item" style="grid-column:1/-1;">
        <span class="label">HP</span>
        <span class="value"><%= m.getCurrentHp() %> / <%= m.getMaxHp() %></span>
    </div>
    <div class="full-width hp-bar-bg">
        <div class="hp-bar-fill" style="width: <%= (m.getCurrentHp() * 100 / Math.max(m.getMaxHp(), 1)) %>%;"></div>
    </div>
    <div class="action-row">
        <form method="post" action="GameServlet">
            <input type="hidden" name="action" value="attack">
            <button type="submit" class="btn btn-red">Attack (10 DMG)</button>
        </form>
    </div>
<% } %>

</div>

</body>
</html>