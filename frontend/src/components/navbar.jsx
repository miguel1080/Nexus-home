import Link  from "./link"
export default function NavBar( ) {
   
    return(
        <header className="bg-[#289FB7] h-28 w-full flex items-center justify-between px-22">
            <img src="/logo_calouros(2).svg" alt="Nexus Homem" width={200} classname=" " />
            <div class="flex gap-8">
                <Link url="/inicio">Dashborad</Link>
                <Link url="/inventario">Inventarios</Link>  
                <Link url="/ocorrencia">Ocorrencias</Link>
                <Link url="/pessoa">Pessoas</Link>
                <Link url="/unidade">Unidades</Link>
                <Link url="/titulos">Titulos</Link>
                
            </div>
        </header>
    )
}   