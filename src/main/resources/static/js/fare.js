function calculateFare(){

let distance =
parseFloat(
document.getElementById(
"distance"
).value);

if(isNaN(distance))
return;

let fare =
50 + (distance * 12);

document.getElementById(
"estimatedFare"
).innerHTML =
"₹" + fare.toFixed(2);
}