import React, { useState, useMemo } from 'react';
import { Bus, Calendar, FileSpreadsheet, Settings, ArrowLeft, Trash2, Plus, Minus, Check } from 'lucide-react';

const DAY_NAMES = ['Domingo', 'Lunes', 'Martes', 'Miércoles', 'Jueves', 'Viernes', 'Sábado'];

export default function App() {
  const [view, setView] = useState('config'); // 'config' | 'table'
  
  // Estados de Configuración
  const [startDate, setStartDate] = useState('2026-01-31');
  const [endDate, setEndDate] = useState('2026-02-26');
  const [columns, setColumns] = useState(6);
  const [activeDays, setActiveDays] = useState({
    1: true, 2: true, 3: true, 4: true, 5: true, 6: true, 0: false
  });

  // Estados de la Tabla
  const [dates, setDates] = useState([]);
  const [data, setData] = useState({});

  // Llaves de pasajes basadas en la configuración (p1, p2, p3...)
  const pasajeKeys = useMemo(() => {
    return Array.from({ length: columns }, (_, i) => `p${i + 1}`);
  }, [columns]);

  const toggleDay = (dayIndex) => {
    setActiveDays(prev => ({ ...prev, [dayIndex]: !prev[dayIndex] }));
  };

  const handleGenerateTable = () => {
    // Generar las fechas omitiendo problemas de zona horaria (usando mediodía)
    let current = new Date(startDate + 'T12:00:00');
    const end = new Date(endDate + 'T12:00:00');
    const newDates = [];
    let count = 0;

    // Límite de seguridad de 366 días para evitar bucles infinitos
    while (current <= end && count < 366) {
      const dayOfWeek = current.getDay();
      
      if (activeDays[dayOfWeek]) {
        const id = current.toISOString().split('T')[0];
        const dd = String(current.getDate()).padStart(2, '0');
        const mm = String(current.getMonth() + 1).padStart(2, '0');
        const yyyy = current.getFullYear();

        newDates.push({
          id,
          fecha: `${dd}/${mm}/${yyyy}`,
          dia: DAY_NAMES[dayOfWeek],
        });
      }
      current.setDate(current.getDate() + 1);
      count++;
    }

    setDates(newDates);
    setView('table');
  };

  const removeDate = (dateId) => {
    setDates(prev => prev.filter(d => d.id !== dateId));
    // Opcional: limpiar los datos de ese día si se desea
    setData(prev => {
      const newData = { ...prev };
      delete newData[dateId];
      return newData;
    });
  };

  const handleInputChange = (dateId, field, value) => {
    setData(prev => ({
      ...prev,
      [dateId]: {
        ...prev[dateId],
        [field]: value
      }
    }));
  };

  const getDailyTotal = (dateId) => {
    const row = data[dateId] || {};
    let sum = 0;
    pasajeKeys.forEach(p => {
      const val = parseFloat(row[p]);
      if (!isNaN(val)) sum += val;
    });
    return sum;
  };

  const getGrandTotal = () => {
    return dates.reduce((acc, date) => acc + getDailyTotal(date.id), 0);
  };

  const exportToCSV = () => {
    const sep = ';';
    const pHeaders = pasajeKeys.map((_, i) => `Pasaje ${i + 1}`).join(sep);
    let csvContent = `Fecha${sep}Día${sep}${pHeaders}${sep}Total Diario\n`;

    // C = código ASCII 67. Si hay 6 pasajes, llegan de C a H. Total sería I.
    const totalColLetter = String.fromCharCode(67 + columns);

    dates.forEach((d, index) => {
      const row = data[d.id] || {};
      const vals = pasajeKeys.map(p => row[p] || '');
      const rowIndex = index + 2;
      
      // Fórmula de suma dinámica (Ej: =C2+D2+E2...)
      const sumParts = pasajeKeys.map((_, i) => `${String.fromCharCode(67 + i)}${rowIndex}`).join('+');
      const formula = `=${sumParts}`;
      
      csvContent += `${d.fecha}${sep}${d.dia}${sep}${vals.join(sep)}${sep}${formula}\n`;
    });

    if (dates.length > 0) {
      // Fórmula del total general en la columna de totales (Ej: =I2+I3+I4...)
      const grandTotalParts = dates.map((_, i) => `${totalColLetter}${i + 2}`).join('+');
      const universalTotalFormula = `=${grandTotalParts}`;
      const emptyCols = sep.repeat(columns + 1); 
      csvContent += `\nTOTAL GENERAL${emptyCols}${universalTotalFormula}\n`;
    }

    const blob = new Blob(["\ufeff" + csvContent], { type: 'text/csv;charset=utf-8;' });
    const url = URL.createObjectURL(blob);
    const link = document.createElement('a');
    link.setAttribute('href', url);
    link.setAttribute('download', `Pasajes_${startDate}_al_${endDate}.csv`);
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
  };

  if (view === 'config') {
    return (
      <div className="min-h-screen bg-slate-100 flex items-center justify-center p-4 font-sans text-slate-800">
        <div className="bg-white max-w-xl w-full rounded-2xl shadow-xl overflow-hidden border border-slate-200">
          <div className="bg-indigo-600 p-6 text-white flex items-center gap-4">
            <div className="p-3 bg-indigo-500 rounded-lg">
              <Settings size={28} />
            </div>
            <div>
              <h1 className="text-2xl font-bold">Configuración Inicial</h1>
              <p className="text-indigo-100 text-sm mt-1">Define el rango y los espacios de pasajes</p>
            </div>
          </div>

          <div className="p-6 md:p-8 space-y-8">
            {/* Fechas */}
            <div>
              <h2 className="text-sm font-bold text-slate-500 uppercase tracking-wider mb-4 flex items-center gap-2">
                <Calendar size={16} /> Rango de Fechas
              </h2>
              <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
                <div>
                  <label className="block text-sm mb-1 font-medium">Desde</label>
                  <input 
                    type="date" 
                    value={startDate}
                    onChange={(e) => setStartDate(e.target.value)}
                    className="w-full p-3 border border-slate-300 rounded-lg focus:ring-2 focus:ring-indigo-500 focus:border-indigo-500 outline-none transition-all"
                  />
                </div>
                <div>
                  <label className="block text-sm mb-1 font-medium">Hasta</label>
                  <input 
                    type="date" 
                    value={endDate}
                    onChange={(e) => setEndDate(e.target.value)}
                    className="w-full p-3 border border-slate-300 rounded-lg focus:ring-2 focus:ring-indigo-500 focus:border-indigo-500 outline-none transition-all"
                  />
                </div>
              </div>
            </div>

            {/* Días de la semana */}
            <div>
              <h2 className="text-sm font-bold text-slate-500 uppercase tracking-wider mb-4">
                Días a incluir por defecto
              </h2>
              <div className="flex flex-wrap gap-2">
                {[1, 2, 3, 4, 5, 6, 0].map(dayIndex => (
                  <button
                    key={dayIndex}
                    onClick={() => toggleDay(dayIndex)}
                    className={`px-4 py-2 rounded-full text-sm font-medium border transition-all flex items-center gap-1
                      ${activeDays[dayIndex] 
                        ? 'bg-indigo-100 border-indigo-300 text-indigo-800' 
                        : 'bg-white border-slate-200 text-slate-500 hover:bg-slate-50'}`}
                  >
                    {activeDays[dayIndex] && <Check size={14} />}
                    {DAY_NAMES[dayIndex]}
                  </button>
                ))}
              </div>
              <p className="text-xs text-slate-400 mt-2">Podrás eliminar días específicos individualmente en la siguiente pantalla.</p>
            </div>

            {/* Cantidad de pasajes */}
            <div>
              <h2 className="text-sm font-bold text-slate-500 uppercase tracking-wider mb-4 flex items-center gap-2">
                <Bus size={16} /> Espacios para Pasajes por Día
              </h2>
              <div className="flex items-center gap-4">
                <button 
                  onClick={() => setColumns(Math.max(1, columns - 1))}
                  disabled={columns <= 1}
                  className="p-3 rounded-lg border border-slate-300 hover:bg-slate-50 disabled:opacity-50 transition-all text-slate-600"
                >
                  <Minus size={20} />
                </button>
                <div className="text-2xl font-bold w-12 text-center text-indigo-600">
                  {columns}
                </div>
                <button 
                  onClick={() => setColumns(Math.min(10, columns + 1))}
                  disabled={columns >= 10}
                  className="p-3 rounded-lg border border-slate-300 hover:bg-slate-50 disabled:opacity-50 transition-all text-slate-600"
                >
                  <Plus size={20} />
                </button>
                <span className="text-sm text-slate-500 ml-2">(Máximo 10)</span>
              </div>
            </div>

            <button 
              onClick={handleGenerateTable}
              className="w-full bg-indigo-600 text-white font-bold py-4 rounded-xl shadow-lg shadow-indigo-200 hover:bg-indigo-700 hover:shadow-xl transition-all active:scale-[0.98]"
            >
              Generar Tabla de Control
            </button>
          </div>
        </div>
      </div>
    );
  }

  // --- VISTA DE TABLA ---
  return (
    <div className="min-h-screen bg-slate-100 p-2 md:p-6 font-sans">
      <div className="max-w-[1400px] mx-auto bg-white rounded-xl shadow-lg border border-slate-200 overflow-hidden">
        
        {/* Encabezado */}
        <div className="bg-indigo-600 p-4 sm:p-6 text-white flex flex-col sm:flex-row justify-between items-start sm:items-center gap-4">
          <div className="flex items-center gap-3">
            <button 
              onClick={() => setView('config')}
              className="p-2 hover:bg-indigo-500 rounded-lg transition-colors mr-2"
              title="Volver a Configuración"
            >
              <ArrowLeft size={24} />
            </button>
            <div className="p-2 bg-indigo-500 rounded-lg hidden sm:block">
              <Bus size={24} />
            </div>
            <div>
              <h1 className="text-xl sm:text-2xl font-bold tracking-tight">Registro de Pasajes</h1>
              <p className="text-sm text-indigo-100 mt-1">
                {dates.length} días generados • {columns} espacios
              </p>
            </div>
          </div>
          <button 
            onClick={exportToCSV} 
            className="flex items-center justify-center gap-2 w-full sm:w-auto bg-white text-indigo-700 px-5 py-2.5 rounded-lg font-semibold hover:bg-indigo-50 shadow-sm transition-all active:scale-95"
          >
            <FileSpreadsheet size={20} />
            <span>Exportar Excel</span>
          </button>
        </div>

        {/* Contenedor de la Tabla */}
        <div className="overflow-x-auto">
          {dates.length === 0 ? (
            <div className="p-12 text-center text-slate-500">
              No hay fechas generadas. Vuelve atrás y ajusta la configuración.
            </div>
          ) : (
            <table className="w-full text-left border-collapse min-w-max">
              <thead>
                <tr className="bg-slate-50 text-slate-600 text-xs sm:text-sm uppercase tracking-wider border-b border-slate-200">
                  <th className="p-4 font-semibold w-28 sticky left-0 bg-slate-50 shadow-[2px_0_5px_-2px_rgba(0,0,0,0.1)]">Fecha</th>
                  <th className="p-4 font-semibold w-28">Día</th>
                  {pasajeKeys.map((_, i) => (
                    <th key={i} className="p-3 font-semibold text-center text-slate-500">
                      P.{i + 1}
                    </th>
                  ))}
                  <th className="p-4 font-bold text-right bg-indigo-50/50 text-indigo-800">Total</th>
                  <th className="p-4 font-semibold text-center w-16">Acción</th>
                </tr>
              </thead>
              <tbody className="divide-y divide-slate-100 text-sm">
                {dates.map((date) => {
                  const rowData = data[date.id] || {};
                  const total = getDailyTotal(date.id);
                  
                  return (
                    <tr key={date.id} className="hover:bg-slate-50 transition-colors group">
                      <td className="p-4 text-slate-800 font-medium whitespace-nowrap sticky left-0 bg-white group-hover:bg-slate-50 shadow-[2px_0_5px_-2px_rgba(0,0,0,0.05)]">
                        {date.fecha}
                      </td>
                      <td className="p-4 text-slate-500">{date.dia}</td>
                      
                      {pasajeKeys.map(p => (
                        <td key={p} className="p-1 sm:p-2">
                          <input
                            type="number"
                            min="0"
                            step="0.1"
                            value={rowData[p] || ''}
                            onChange={(e) => handleInputChange(date.id, p, e.target.value)}
                            className="w-16 sm:w-20 p-2 border border-slate-200 rounded-md text-center focus:outline-none focus:ring-2 focus:ring-indigo-500 focus:border-indigo-500 transition-all bg-white group-hover:border-slate-300 placeholder:text-slate-200"
                            placeholder="0.00"
                          />
                        </td>
                      ))}
                      
                      <td className="p-4 text-right font-bold text-indigo-700 bg-indigo-50/30">
                        {total > 0 ? total.toFixed(2) : '-'}
                      </td>
                      <td className="p-2 text-center">
                        <button 
                          onClick={() => removeDate(date.id)}
                          className="p-2 text-slate-400 hover:text-red-500 hover:bg-red-50 rounded-lg transition-all"
                          title="Omitir este día"
                        >
                          <Trash2 size={18} />
                        </button>
                      </td>
                    </tr>
                  );
                })}
              </tbody>
              <tfoot className="bg-slate-800 text-white">
                <tr>
                  <td colSpan={columns + 2} className="p-5 text-right font-bold uppercase tracking-wider text-sm sm:text-base">
                    Total General:
                  </td>
                  <td className="p-5 text-right font-black text-xl text-indigo-300">
                    {getGrandTotal().toFixed(2)}
                  </td>
                  <td></td>
                </tr>
              </tfoot>
            </table>
          )}
        </div>
      </div>
      
      <p className="text-center text-slate-500 text-xs sm:text-sm mt-6 max-w-3xl mx-auto">
        <strong>Tip:</strong> Si deseas omitir un día específico (ej. un feriado o un sábado que no trabajaste), usa el ícono de la papelera en esa fila. El Excel se ajustará perfectamente.
      </p>
    </div>
  );
}
