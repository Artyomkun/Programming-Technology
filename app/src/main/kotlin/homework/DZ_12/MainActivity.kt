package homework.DZ_12

import android.Manifest
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.Marker
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.gms.tasks.CancellationTokenSource
import homework.R
import homework.databinding.ActivityDz12Binding

class MainActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var binding: ActivityDz12Binding
    private lateinit var googleMap: GoogleMap
    private lateinit var fusedLocationClient: FusedLocationProviderClient

    private var currentLocationMarker: Marker? = null
    private var isMapReady = false

    private val locationPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val fineGranted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] ?: false
        val coarseGranted = permissions[Manifest.permission.ACCESS_COARSE_LOCATION] ?: false

        if (fineGranted || coarseGranted) {
            if (isMapReady) {
                enableMyLocationAndFetchPosition()
            }
        } else {
            binding.tvStatus.text = getString(R.string.dz12_permission_denied)
            Toast.makeText(this, R.string.dz12_permission_denied, Toast.LENGTH_LONG).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDz12Binding.inflate(layoutInflater)
        setContentView(binding.root)

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        val mapFragment = supportFragmentManager.findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)

        setupUI()
    }

    private fun setupUI() {
        binding.fabMyLocation.setOnClickListener {
            if (hasLocationPermission()) {
                fetchAndCenterCurrentLocation()
            } else {
                requestLocationPermissions()
            }
        }

        binding.chipGroupMapType.setOnCheckedStateChangeListener { _, checkedIds ->
            if (!isMapReady) return@setOnCheckedStateChangeListener
            val selectedId = checkedIds.firstOrNull() ?: return@setOnCheckedStateChangeListener

            googleMap.mapType = when (selectedId) {
                R.id.chip_satellite -> GoogleMap.MAP_TYPE_SATELLITE
                R.id.chip_terrain -> GoogleMap.MAP_TYPE_TERRAIN
                R.id.chip_hybrid -> GoogleMap.MAP_TYPE_HYBRID
                else -> GoogleMap.MAP_TYPE_NORMAL
            }
        }
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        isMapReady = true

        googleMap.uiSettings.apply {
            isZoomControlsEnabled = true
            isCompassEnabled = true
            isMyLocationButtonEnabled = false
        }

        if (hasLocationPermission()) {
            enableMyLocationAndFetchPosition()
        } else {
            requestLocationPermissions()
        }
    }

    private fun hasLocationPermission(): Boolean {
        val fineGranted = ContextCompat.checkSelfPermission(
            this, Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        val coarseGranted = ContextCompat.checkSelfPermission(
            this, Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        return fineGranted || coarseGranted
    }

    private fun requestLocationPermissions() {
        locationPermissionLauncher.launch(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION
            )
        )
    }

    @SuppressLint("MissingPermission")
    private fun enableMyLocationAndFetchPosition() {
        if (!hasLocationPermission()) return

        googleMap.isMyLocationEnabled = true
        fetchAndCenterCurrentLocation()
    }

    @SuppressLint("MissingPermission")
    private fun fetchAndCenterCurrentLocation() {
        if (!hasLocationPermission()) {
            requestLocationPermissions()
            return
        }

        binding.tvStatus.text = getString(R.string.dz12_finding_location)

        fusedLocationClient.lastLocation.addOnSuccessListener { location ->
            if (location != null) {
                updateLocationOnMap(location.latitude, location.longitude)
            } else {
                val cancellationTokenSource = CancellationTokenSource()
                fusedLocationClient.getCurrentLocation(
                    Priority.PRIORITY_HIGH_ACCURACY,
                    cancellationTokenSource.token
                ).addOnSuccessListener { currentLocation ->
                    if (currentLocation != null) {
                        updateLocationOnMap(currentLocation.latitude, currentLocation.longitude)
                    } else {
                        binding.tvStatus.text = getString(R.string.dz12_location_disabled)
                    }
                }.addOnFailureListener {
                    binding.tvStatus.text = getString(R.string.dz12_location_disabled)
                }
            }
        }.addOnFailureListener {
            binding.tvStatus.text = getString(R.string.dz12_location_disabled)
        }
    }

    private fun updateLocationOnMap(lat: Double, lng: Double) {
        val currentLatLng = LatLng(lat, lng)

        currentLocationMarker?.remove()
        currentLocationMarker = googleMap.addMarker(
            MarkerOptions()
                .position(currentLatLng)
                .title(getString(R.string.dz12_my_location_marker))
                .snippet(getString(R.string.dz12_my_location_snippet, lat, lng))
        )
        currentLocationMarker?.showInfoWindow()

        googleMap.animateCamera(
            CameraUpdateFactory.newLatLngZoom(currentLatLng, 15f)
        )

        binding.tvStatus.text = getString(
            R.string.dz12_my_location_snippet, lat, lng
        )
    }
}
