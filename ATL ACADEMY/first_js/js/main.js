// console.log("Emın");
// console.log("22");
// console.log("Cebrayilov");
// let a = 20
// let b = 35
// console.log(a + b);
// let ad = prompt("adinizi daxil edin")
// console.log("salam," + ad);
// let a = 17
// let b = 120
// if (a<b) {
//    console.log("a ededi b den kicikdir");
// }
// else if (a == b) {
//    console.log("a ededi b ededine beraberdir");
// }
// else{
//     console.log("a ededi b den boyukdur");

// }

// function add(a,b){
//    return a + b;
// }
// // console.log(add(5,17));


// function p(a){
//    return 4*a;
// }
// console.log(p(5));

// function s(a){
//    return a*a;
// }
// console.log(s(5));

// const kvadrat = (a,n) => a**n;
// console.log(kvadrat(5,2));

// for(let i = 100; i <=999; i++)
//    if(i % 10 == 0){
//       console.log(i);
//    }

// let name = "Cebra.yilov"
// console.log(name.indexOf("."));

// let numbers = [1, 7, 25, 43];
// let cem = 0;
// for(let i = 0; i < numbers.length; i++){
//    cem = cem + numbers[i]
// }
// console.log(cem);
// % evez elemek ucun
// let text = "ceb%ra%yil%o%v"
// console.log(text.replaceAll("%","7"));

// let a = +prompt("1 ci ededi daxil et");
// let b = +prompt("2 ci ededi daxil et");
// let c = +prompt("3 cu ededi daxil et");
// let d = +prompt("4 cu ededi daxil et");

// if(a > b && a>c && a > d){
//    console.log("1 ci eded en boyukdur",a);
// }else if(b > a && b > c && b > d){
//    console.log("2 ci eded en boyukdur",b);
// }
// else if(c > a && c > b && c > d){
//    console.log("3 cu eded en boyukdur",c);
// }
// else{
//    console.log("4 cu eded en boyukdur",d);
// }

// const fronted = ["HTML","CSS","JS","React","Redux"];
// const backEnd = ["Node","Express","MongoDB"];

// const fullStack = fronted.concat(backEnd)
// console.log(fullStack);

// const ages = [19,22,19,24,20,25,26,24,25,24];
// const sum = ages.reduce((x,n) => x + n, 0);
// const average = sum / ages.length;
// console.log("Ortalama yas", average);

// let myText = "An Array is a colletion of items of same data type stored at contiguos memory locations.";
// let smallA = myText.split("a").length-1
// console.log(smallA);
// let bigA = myText.split("A").length-1
// console.log(bigA);

// console.log("a larin cemi", smallA + bigA);

// let num=7
// let num2=20
// let total=num+num2
// console.log(num==="7");

// for (var i = 0; i < 20; i++) {


// }
// console.log(i);
// let num =0
// while (num <=10) {
//     if(num%2==0){
//         console.log(num);
//     }
//         num++
// }

// let firstArray = [1, 4, 6, 4, 7, 9, 0, 4, 5, 6, 3]
// console.log(firstArray[firstArray.length-1]);

// let newbtn = document.createElement("button");
// newbtn.textContent = "click et";
// document.body.appendChild(newbtn);
// newbtn.addEventListener("click",function(){
//     newp.textContent = "\salamasdnasldlas";
// })



// let newp = document.createElement("p");
// newp.textContent = "Hello how are you";
// document.body.appendChild(newp)

// let newbtn = document.createElement("button");
// newbtn.textContent = "li elave et";
// document.body.appendChild(newbtn)
// let ul = document.getElementsByClassName("ul")[0]
// newbtn.addEventListener("click",function(){
//       const newli = document.createElement('li'); // Yeni <li> yaradırıq
//       newli.textContent = 'Yeni element';         // Mətn təyin edirik
//       ul.appendChild(newli)
// })

// let myinput = document.createElement("input")


// let newinput = document.createElement("input");
// newinput.textContent = ""


// document.addEventListener("keydown", function(event) {
//       console.log("Daxil olunan hərf:", event.key);
//     });

// let name="Ravan"
// let student={
//   name: "Emin"

// }
// let {name:studentName}=student
// console.log(studentName);

// let student={
//   name:"Emin",
//   surname:"Jabrayilof",
//   age:22
// }
// let {name,...about}=student
// console.log(about);

// const myArry=[1,2,4,7,"Emin",true,undefined]
// let [,,,...object]=myArry
// console.log(object);

// let eded = +prompt("eded daxil edin");
// let cavab = 1;

// if(eded < 0){
//     console.log("eded sifirdan kicikdir, faktorial tapilmir");
    
// }
// for(let i = 1; i <= eded; i++){
//     cavab = cavab *i;
// }
// console.log(cavab);

// let eded = +prompt("eded daxil edin")
// let netice = 0


// for (let i = 1; i < eded; i++) {
//     if (eded % i == 0) {
//         netice = netice + i
//     }
    
// }
// if(eded == netice){
//     console.log("eded mukemmel ededir", eded);
    
// }
// else{
//     console.log("eded mukemmel eded deyil",eded);
    
// }

// let eded = +prompt("eded daxil edin")
// let netice = 0


// for (let i = 0; i < eded; i++) {
//     if(eded % i == 0){
//         netice = netice + i
//     }
    
// }
// if(eded == netice){
//     console.log();
    
// }


// let array = [23,54,78,43,97,84];


// for(let i=0; i <array.length; i++){
//     if () {
        
//     }
// }



// let eded = +prompt("eded daxil edin")


// for(let i = 0; i <)

// let text = "Salam necesen Emin salam haradasan neynirsen salam";

// let word = "salam";

// let words = text.split(" ");
// let count = 0;
// for(let i =0; i< words.length; i++){
//     if(words[i] === word){
//         count++;
//     }
// }

// console.log(`${word} - sozu ${count} defe yazilib.`);


// let eded = +prompt("eded daxil edin")

// if (eded < 0) {
//     console.log("eded menfidir");
// }
// else if (eded === 0){
//     console.log("eded 0 a beraberdir");
// }
// else if (isNaN(eded)){
//     console.log("zehmet olmasa duzgun eded daxil edin");
    
// }
// else{
//     console.log("eded musbetdir")
// }

// let arr = [15,27,9,67,78,33];

// let min = arr[0];
// let max = arr[0];



// for (let i = 1; i < array.length; i++) {
//     if(arr[i] < min){
//         console.log("eded en boyukdur")
//     }
        
//     if(arr[i] > max){
//         console.log("eded en kicikdir")
//     }   
        
// }
// let ferq = max - min;

let arr = [15, 27, 9, 67, 78, 33];

let min = arr[0];
let max = arr[0];

for (let i = 0; i < arr.length; i++) {
    if (arr[i] < min) {
        min = arr[i];
    }
    if (arr[i] > max) {
        max = arr[i];
    }
}

let ferq = max - min;

console.log("Ən kiçik ədəd:", min);
console.log("Ən böyük ədəd:", max);
console.log("Fərq:", ferq);