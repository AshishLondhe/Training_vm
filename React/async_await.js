function fetchData(){
    return new Promise((resolve,reject)=>{
        setTimeout(()=>{
            console.log("Data fetched")
            resolve()
            // reject() // to simulate an error
        },1000)
    })
}

function displayData(){
    console.log("Data displayed")
}

async function main(){
    await fetchData()       // pauses here until fetchData's Promise resolves
    displayData()	//await can be used only inside async block	
}

//function call
main()