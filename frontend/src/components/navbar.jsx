import Link  from "./link"
export default function NavBar( ) {
   
    return(
        <header className="bg-[#289FB7] h-28 w-full flex items-center justify-between px-6 sm:px-10">
            <img src="/logo_calouros(2).svg" alt="Nexus Home" width={200} />
            <div className="flex gap-8">
                <Link url="/inicio">Dashboard</Link>
                <Link url="/inventario">Inventarios</Link>  
                <Link url="/ocorrencia">Ocorrencias</Link>
                <Link url="/pessoa">Pessoas</Link>
                <Link url="/unidade">Unidades</Link>
                <Link url="/titulos">Titulos</Link>
                
            </div>
        </header>
    )
}   
